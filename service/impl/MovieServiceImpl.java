package service.impl;

import java.util.List;

import logic_business.MovieService;
import model.Movie;
import repository.MovieRepository;

public class MovieServiceImpl implements MovieService {
    private final MovieRepository movieRepository;
    
    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }
    
    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAllMovies();
    }

    
    @Override
    public List<Movie> getNowShowingMovies() {
        return movieRepository.findNowShowingMovies();
    }
    
    @Override
    public List<Movie> getComingSoonMovies() {
        return movieRepository.findComingSoonMovies();
    }
    
    @Override
    public Movie getMovieById(String id) {
        return movieRepository.findById(id);
    }
}