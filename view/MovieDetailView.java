package view;

import endpoint.MovieController;
import model.Movie;

public class MovieDetailView implements View {
    private Movie movie;
    private MovieController controller;
    
    public MovieDetailView(MovieController controller) {
        this.setController(controller);
    }
    
    public void setMovie(Movie movie) {
        this.movie = movie;
    }
    
    @Override
    public void render() {
        System.out.println("=== Movie Details ===");
        System.out.println("Title: " + movie.getTitle());
        System.out.println("Genre: " + movie.getGenre());
        System.out.println("Rating: " + movie.getRating());
        System.out.println("Description: " + movie.getDescription());
    }
    
    @Override
    public void update() {
        // In a real web application, this would update the DOM
        render();
    }

	public MovieController getController() {
		return controller;
	}

	public void setController(MovieController controller) {
		this.controller = controller;
	}
}