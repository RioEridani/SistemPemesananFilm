package endpoint;

import java.util.List;

import logic_business.MovieService;
import model.Movie;

public class MovieController {
    private final MovieService movieService;
    
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }
    
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }
    
    public List<Movie> getNowShowingMovies() {
        return movieService.getNowShowingMovies();
    }
    
    public List<Movie> getComingSoonMovies() {
        return movieService.getComingSoonMovies();
    }
    
    public Movie getMovieById(String movieId) {
        return movieService.getMovieById(movieId);
    }
}
