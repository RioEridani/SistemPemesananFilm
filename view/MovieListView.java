package view;

import java.util.List;

import endpoint.MovieController;
import model.Movie;

public class MovieListView implements View {
    private List<Movie> movies;
    private MovieController controller;
    
    public MovieListView(MovieController controller) {
        this.controller = controller;
    }
    
    public void setMovies(List<Movie> movies) {
        this.movies = movies;
    }
    
    @Override
    public void render() {
        System.out.println("=== Movies ===");
        for (Movie movie : movies) {
            System.out.println(movie.getTitle() + " - " + movie.getGenre() + " - " + movie.getRating());
        }
    }
    
    @Override
    public void update() {
        // In a real web application, this would update the DOM
        render();
    }
}