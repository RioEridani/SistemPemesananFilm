package main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

import data_access.BookingRepositoryImpl;
import data_access.MovieRepositoryImpl;
import data_access.UserRepositoryImpl;
import endpoint.BookingController;
import endpoint.MovieController;
import endpoint.UserController;
import logic_business.BookingService;
import logic_business.MovieService;
import logic_business.UserService;
import model.Booking;
import model.Movie;
import model.User;
import payment_flow.CreditCardPayment;
import payment_flow.DigitalWalletPayment;
import payment_flow.PaymentStrategy;
import repository.BookingRepository;
import repository.MovieRepository;
import repository.UserRepository;
import service.impl.BookingServiceImpl;
import service.impl.MovieServiceImpl;
import service.impl.UserServiceImpl;
import view.MovieDetailView;
import view.MovieListView;
import view.PaymentView;

public class CinemaSelectApplication {
    private static Scanner scanner = new Scanner(System.in);
    private static MovieController movieController;
    private static UserController userController;
    private static BookingController bookingController;
    private static MovieListView movieListView;
    private static MovieDetailView movieDetailView;
    private static PaymentView paymentView;
    private static User currentUser = null;
    
    public static void main(String[] args) {
        initializeApplication();
        
        System.out.println("=== Welcome to CinemaTown ===");
        System.out.println("Booking Your Movie For New Experience!");
        System.out.println();
        
        while (true) {
            if (currentUser == null) {
                showMainMenu();
            } else {
                showUserMenu();
            }
        }
    }
    
    private static void initializeApplication() {
        // Initialize repositories
        MovieRepository movieRepository = new MovieRepositoryImpl();
        UserRepository userRepository = new UserRepositoryImpl();
        BookingRepository bookingRepository = new BookingRepositoryImpl();
        
        // Add sample movies to the repository
        initializeSampleData(movieRepository);
        
        // Initialize services
        MovieService movieService = new MovieServiceImpl(movieRepository);
        UserService userService = new UserServiceImpl(userRepository);
        BookingService bookingService = new BookingServiceImpl(bookingRepository);
        
        // Initialize controllers
        movieController = new MovieController(movieService);
        userController = new UserController(userService);
        bookingController = new BookingController(bookingService, movieService);
        
        // Initialize views
        movieListView = new MovieListView(movieController);
        movieDetailView = new MovieDetailView(movieController);
        paymentView = new PaymentView(bookingController);
    }
    
    private static void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Browse Movies");
        System.out.println("2. Login");
        System.out.println("3. Register");
        System.out.println("4. Exit");
        System.out.print("Please select an option (1-4): ");
        
        int choice = getIntInput(1, 4);
        
        switch (choice) {
            case 1:
                browseMovies();
                break;
            case 2:
                login();
                break;
            case 3:
                register();
                break;
            case 4:
                System.out.println("Thank you for using CinemaTown. Goodbye!");
                System.exit(0);
                break;
        }
    }
    
    private static void showUserMenu() {
        System.out.println("\n=== Welcome, " + currentUser.getName() + "! ===");
        System.out.println("1. Mencari Film");
        System.out.println("2. Memesan Film");
        System.out.println("3. Melihat Pesanan");
        System.out.println("4. Profil Saya");
        System.out.println("5. Logout");
        System.out.print("Please select an option (1-5): ");
        
        int choice = getIntInput(1, 5);
        
        switch (choice) {
            case 1:
                browseMovies();
                break;
            case 2:
                bookMovie();
                break;
            case 3:
                viewMyBookings();
                break;
            case 4:
                viewProfile();
                break;
            case 5:
                logout();
                break;
        }
    }
    
    private static void browseMovies() {
        System.out.println("\n=== Pencarian Film ===");
        System.out.println("1. Sedang Tayang");
        System.out.println("2. Yang Akan Tayang");
        System.out.println("3. Semua Fim");
        System.out.println("4. Kembali Ke Main Menu");
        System.out.print("Silahkan Pilih Opsi (1-4): ");
        
        int choice = getIntInput(1, 4);
        List<Movie> movies = new ArrayList<>();
        
        switch (choice) {
            case 1:
                movies = movieController.getNowShowingMovies();
                System.out.println("\n=== Sedang Tayang ===");
                break;
            case 2:
                movies = movieController.getComingSoonMovies();
                System.out.println("\n=== Yang Akan Tayang ===");
                break;
            case 3:
                movies = movieController.getAllMovies();
                System.out.println("\n=== Semua Film ===");
                break;
            case 4:
                return;
        }
        
        if (movies.isEmpty()) {
            System.out.println("Tidak Ada Film Yang Tersedia Di Kategori Tersebut.");
            return;
        }
        
        displayMovieList(movies);
        
        System.out.print("\nSelect a movie to view details (1-" + movies.size() + ") or 0 to go back: ");
        int movieChoice = getIntInput(0, movies.size());
        
        if (movieChoice > 0) {
            Movie selectedMovie = movies.get(movieChoice - 1);
            displayMovieDetails(selectedMovie);
        }
    }
    
    private static void displayMovieList(List<Movie> movies) {
        for (int i = 0; i < movies.size(); i++) {
            Movie movie = movies.get(i);
            System.out.printf("%d. %s (%s) - Rating: %.1f%n", 
                i + 1, movie.getTitle(), movie.getGenre(), movie.getRating());
        }
    }
    
    private static void displayMovieDetails(Movie movie) {
        System.out.println("\n=== Movie Details ===");
        System.out.println("Judul: " + movie.getTitle());
        System.out.println("Genre: " + movie.getGenre());
        System.out.println("Rating: " + movie.getRating() + "/5.0");
        System.out.println("Deskripsi: " + movie.getDescription());
        System.out.println("Status: " + (movie.isNowShowing() ? "Sedang Tayang" : "Yang Akan Tayang"));
        
        if (currentUser != null && movie.isNowShowing()) {
            System.out.println("\n1. Pesan Film Ini");
            System.out.println("2. Kembali Ke List Film");
            System.out.print("Choose an option: ");
            
            int choice = getIntInput(1, 2);
            if (choice == 1) {
                startBookingProcess(movie);
            }
        }
    }
    
    private static void bookMovie() {
        List<Movie> nowShowingMovies = movieController.getNowShowingMovies();
        
        if (nowShowingMovies.isEmpty()) {
            System.out.println("Tidak Ada Film Yang Sedang Tayang Saat Ini.");
            return;
        }
        
        System.out.println("\n=== Pemesanan Film ===");
        displayMovieList(nowShowingMovies);
        
        System.out.print("Memilih Film Untuk Di Pesan (1-" + nowShowingMovies.size() + ") or 0 to Batal: ");
        int choice = getIntInput(0, nowShowingMovies.size());
        
        if (choice > 0) {
            Movie selectedMovie = nowShowingMovies.get(choice - 1);
            startBookingProcess(selectedMovie);
        }
    }
    
    private static void startBookingProcess(Movie movie) {
        System.out.println("\n=== Pesanan: " + movie.getTitle() + " ===");
        
        // Select showtime
        String showtime = selectShowtime();
        if (showtime == null) return;
        
        // Select seats
        List<String> seats = selectSeats();
        if (seats.isEmpty()) return;
        
        // Calculate total
        double ticketPrice = 60500; // Base ticket price
        double total = seats.size() * ticketPrice;
        
        // Show booking summary
        System.out.println("\n=== Booking Summary ===");
        System.out.println("Film: " + movie.getTitle());
        System.out.println("Jadwal Tayang: " + showtime);
        System.out.println("Kursi: " + String.join(", ", seats));
        System.out.println("Nomor Pesanan: " + seats.size());
        System.out.printf("Total: Rp%.2f%n", total);
        
        System.out.print("\nKonfirmasi Pesanan? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("y") || confirm.equals("yes")) {
            processPayment(movie, showtime, seats, total);
        } else {
            System.out.println("Gagal Memesan.");
        }
    }
    
    private static String selectShowtime() {
        System.out.println("\n=== Silahkan Memilih Jadwal Tayang Film ===");
        List<String> showtimes = Arrays.asList(
            "9:00 AM", "14:00 PM", "4:00 PM", "17:00 PM", "20:00 PM"
        );
        
        for (int i = 0; i < showtimes.size(); i++) {
            System.out.println((i + 1) + ". " + showtimes.get(i));
        }
        
        System.out.print("Silahkan Memilih Jadwal Tayang Film (1-" + showtimes.size() + ") or 0 to cancel: ");
        int choice = getIntInput(0, showtimes.size());
        
        return choice > 0 ? showtimes.get(choice - 1) : null;
    }
    
    private static List<String> selectSeats() {
        System.out.println("\n=== Silahkan Memilih Kursi ===");
        System.out.println("Kursi Tersedia: A1, A2, A3, A4, A5, B1, B2, B3, B4, B5, C1, C2, C3, C4, C5, D1, D2, D3, D4, D5, E1, E2, E3, E4, E5");
        System.out.println("Silahkan Masukkan Nomor Kursi Yang Dipisahkan Dengan Koma (e.g., A1,A2,B3):");
        System.out.print("Kursi: ");
        
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("Tidak Ada Kursi Yang Di Pilih.");
            return new ArrayList<>();
        }
        
        List<String> seats = new ArrayList<>();
        String[] seatArray = input.split(",");
        
        for (String seat : seatArray) {
            seats.add(seat.trim().toUpperCase());
        }
        
        System.out.println("Silahkan Memilih Kursi: " + String.join(", ", seats));
        return seats;
    }
    
    private static void processPayment(Movie movie, String showtime, List<String> seats, double total) {
        System.out.println("\n=== Pembayaran ===");
        System.out.println("1. Credit Card");
        System.out.println("2. Digital Wallet");
        System.out.println("3. Cancel");
        System.out.print("Select payment method: ");
        
        int choice = getIntInput(1, 3);
        
        switch (choice) {
            case 1:
                processCreditCardPayment(movie, showtime, seats, total);
                break;
            case 2:
                processDigitalWalletPayment(movie, showtime, seats, total);
                break;
            case 3:
                System.out.println("Pembayaran Gagal.");
                break;
        }
    }
    
    private static void processCreditCardPayment(Movie movie, String showtime, List<String> seats, double total) {
        System.out.println("\n=== Credit Card Payment ===");
        
        System.out.print("Nama Pemilik Kartu: ");
        String cardholderName = scanner.nextLine().trim();
        
        System.out.print("Nomor Kartu (16 digits): ");
        String cardNumber = scanner.nextLine().trim();
        
        System.out.print("Expiry Month (MM): ");
        String expiryMonth = scanner.nextLine().trim();
        
        System.out.print("Expiry Year (YYYY): ");
        String expiryYear = scanner.nextLine().trim();
        
        System.out.print("CVV (3 digits): ");
        String cvv = scanner.nextLine().trim();
        
        // Create and set payment strategy directly in the controller
        PaymentStrategy creditCardStrategy = new CreditCardPayment(cardNumber, cardholderName, expiryMonth, expiryYear, cvv);
        bookingController.setPaymentMethod(creditCardStrategy);
        
        try {
            Booking booking = bookingController.createBooking(
                currentUser.getId(), movie.getId(), showtime, seats, total);
            
            System.out.println("\n=== Konfirmasi Pesanan! ===");
            System.out.println("Code Pesanan: " + booking.getConfirmationCode());
            System.out.println("Metode Pembayaran: Credit Card");
            System.out.println("Terima Kasih Anda Telah Melakukan Pemesanan!");
            
        } catch (Exception e) {
            System.out.println("Booking failed: " + e.getMessage());
            e.printStackTrace(); // For debugging
        }
    }
    
    private static void processDigitalWalletPayment(Movie movie, String showtime, List<String> seats, double total) {
        System.out.println("\n=== Metode Pembayaran Dompet Digital ===");
        System.out.println("1. OVO");
        System.out.println("2. GoPay");
        System.out.println("3. ShopeePay");
        System.out.print("Silahkan Pilih Metode Pembayaran Dompet Digital: ");
        
        int choice = getIntInput(1, 3);
        String walletType = "";
        
        switch (choice) {
            case 1: walletType = "OVO"; break;
            case 2: walletType = "GoPay"; break;
            case 3: walletType = "ShopeePal"; break;
        }
        
        System.out.print("Account ID/Email: ");
        String accountId = scanner.nextLine().trim();
        
        // Create and set payment strategy directly in the controller
        PaymentStrategy walletStrategy = new DigitalWalletPayment(walletType, accountId);
        bookingController.setPaymentMethod(walletStrategy);
        
        try {
            Booking booking = bookingController.createBooking(
                currentUser.getId(), movie.getId(), showtime, seats, total);
            
            System.out.println("\n=== Konfirmasi Pesanan! ===");
            System.out.println("Metode Pembayaran: " + walletType);
            System.out.println("Code Konfirmasi: " + booking.getConfirmationCode());
            System.out.println("Terima Kasih Anda Telah Melakukan Pemesanan!");
            
        } catch (Exception e) {
            System.out.println("Pesanan Gagal: " + e.getMessage());
            e.printStackTrace(); // For debugging
        }
    }
    
    private static void login() {
        System.out.println("\n=== Login ===");
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        
        if (userController.loginUser(email, password)) {
            currentUser = userController.getUserByEmail(email);
            System.out.println("Login Berhasil! Selamat Datang, " + currentUser.getName());
        } else {
            System.out.println("Invalid email or password. Please try again.");
        }
    }
    
    private static void register() {
        System.out.println("\n=== Pendaftaran ===");
        System.out.print("Full Name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        
        try {
            User newUser = userController.registerUser(name, email, password);
            System.out.println("Pendaftaran Berhasil! Selamat Datang, " + newUser.getName());
            currentUser = newUser;
        } catch (Exception e) {
            System.out.println("Pendaftaran Gagal: " + e.getMessage());
        }
    }
    
    private static void viewMyBookings() {
        System.out.println("\n=== Pesanan Saya ===");
        List<Booking> bookings = bookingController.getUserBookings(currentUser.getId());
        
        if (bookings.isEmpty()) {
            System.out.println("Anda Belum Memiliki Pesanan.");
            return;
        }
        
        for (int i = 0; i < bookings.size(); i++) {
            Booking booking = bookings.get(i);
            Movie movie = movieController.getMovieById(booking.getMovieId());
            
            System.out.printf("%d. %s%n", i + 1, movie != null ? movie.getTitle() : "Unknown Movie");
            System.out.printf("   Jadwal Tayang: %s%n", booking.getShowtime());
            System.out.printf("   Kursi: %s%n", String.join(", ", booking.getSeats()));
            System.out.printf("   Total: $%.2f%n", booking.getTotalAmount());
            System.out.printf("   Konfirmasi: %s%n", booking.getConfirmationCode());
            System.out.printf("   Dipesan Oleh: %s%n", booking.getBookingDate());
            System.out.println();
        }
    }
    
    private static void viewProfile() {
        System.out.println("\n=== My Profile ===");
        System.out.println("Nama: " + currentUser.getName());
        System.out.println("Email: " + currentUser.getEmail());
        System.out.println("Berlangganan Sejak: " + currentUser.getMemberSince());
        
        List<Booking> bookings = bookingController.getUserBookings(currentUser.getId());
        System.out.println("Total Pesanan: " + bookings.size());
    }
    
    private static void logout() {
        currentUser = null;
        System.out.println("Logged out Berhasil. Terima Kasih Telah Menggunakan CinemaTown!");
    }
    
    private static int getIntInput(int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.print("Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
    
    private static void initializeSampleData(MovieRepository movieRepository) {
        // Create and add sample movies
        Movie movie1 = new Movie();
        movie1.setId(UUID.randomUUID().toString());
        movie1.setTitle("Modal Nekad");
        movie1.setDescription("Putus asa ingin membayar tagihan medis ayah mereka, toga bersaudara terlibat dunia penuh masalah saat mereka mencoba merampok rumah seorang bos mafia.");
        movie1.setGenre("Drama, Comedi");
        movie1.setRating(4.2);
        movie1.setImageUrl("https://m.media-amazon.com/images/M/MV5BZDhiZmFjMTUtMzQyYy00MmEyLWJiNjMtN2Q1YmZjZDViYjVhXkEyXkFqcGc@.V1_UY1200_CR85,0,630,1200_AL.jpg");
        movie1.setNowShowing(true);
        
        Movie movie2 = new Movie();
        movie2.setId(UUID.randomUUID().toString());
        movie2.setTitle("Agak Laen");
        movie2.setDescription("Dalam Komedi unik ini, sekelompok teman yang mengelola rumah hantu terjerat dalam kasus hilangnya seorang polisi.");
        movie2.setGenre("Comedi");
        movie2.setRating(4.5);
        movie2.setImageUrl("https://th.bing.com/th/id/OIP.9Hq1zgarD8410tNdWEE2PwHaJQ?rs=1&pid=ImgDetMain");
        movie2.setNowShowing(true);
        
        Movie movie3 = new Movie();
        movie3.setId(UUID.randomUUID().toString());
        movie3.setTitle("Fast X");
        movie3.setDescription("Dom Toretto menghadapi tantangan paling berbahaya saat berpacu menyelamatkan keluarganya dari musuh bebuyutan yang menyimpan dendam kesumat dan amarah besar di jalanan.");
        movie3.setGenre("Action");
        movie3.setRating(4.8);
        movie3.setImageUrl("https://th.bing.com/th/id/OIP.4fkRVizztY2GhZ1hzEwZyQHaKj?rs=1&pid=ImgDetMain");
        movie3.setNowShowing(true);
        
        Movie movie4 = new Movie();
        movie4.setId(UUID.randomUUID().toString());
        movie4.setTitle("Home Seet Loam");
        movie4.setDescription("Ingin Keluar dari rumah keluarganya yang penuh sesak, seorang pekerja kantoran berjung menghadapi berbagaitantangan yang terus muncul dalam menemukan rumah idamananya.");
        movie4.setGenre("Drama");
        movie4.setRating(4.7);
        movie4.setImageUrl("https://static.promediateknologi.id/crop/0x0:0x0/0x0/webp/photo/p2/01/2024/09/28/461243679_552366153888885_2031440791834582620_n-297141874.jpg");
        movie4.setNowShowing(false);
        
        Movie movie5 = new Movie();
        movie5.setId(UUID.randomUUID().toString());
        movie5.setTitle("Mission: Impossible - Dead Reckoning Part One");
        movie5.setDescription("Waktu hampir habis dan musuh tersebar  di mana - mana. Ethan Hunt dan tim IMF - nya harus bergegas untuk mencegah agar kecerdasan buatan yang jahat tidak mengambil alih dunia.");
        movie5.setGenre("Action");
        movie5.setRating(4.8);
        movie5.setImageUrl("https://thedailyguardian.com/wp-content/uploads/2023/08/2-missionimpossible.jpg");
        movie5.setNowShowing(true);
        
        // Save movies to repository
        movieRepository.save(movie1);
        movieRepository.save(movie2);
        movieRepository.save(movie3);
        movieRepository.save(movie4);
        movieRepository.save(movie5);
    }
}