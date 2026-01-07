package data_access;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import model.Movie;
import repository.MovieRepository;

public class MovieRepositoryImpl implements MovieRepository {
    private Map<String, Movie> movies = new HashMap<>();
    
    @Override
    public List<Movie> findAllMovies() {
        return new ArrayList<>(movies.values());
    }
    
    @Override
    public List<Movie> findNowShowingMovies() {
        return movies.values().stream()
                .filter(Movie::isNowShowing)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Movie> findComingSoonMovies() {
        return movies.values().stream()
                .filter(movie -> !movie.isNowShowing())
                .collect(Collectors.toList());
    }
    
    @Override
    public Movie findById(String id) {
        return movies.get(id);
    }
    
    @Override
    public void save(Movie movie) {
        movies.put(movie.getId(), movie);
    }

}