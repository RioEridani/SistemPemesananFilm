package repository;

import java.util.List;
import model.Movie;

public interface MovieRepository {
    List<Movie> findAllMovies();
    List<Movie> findNowShowingMovies();
    List<Movie> findComingSoonMovies();
    Movie findById(String id);
    void save(Movie movie);
}