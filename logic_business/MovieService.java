package logic_business;

import java.util.List;

import model.Movie;

public interface MovieService {
    List<Movie> getAllMovies();
    List<Movie> getNowShowingMovies();
    List<Movie> getComingSoonMovies();
    Movie getMovieById(String id);
}