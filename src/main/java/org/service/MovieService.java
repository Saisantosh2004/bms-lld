package org.service;

import org.model.Movie;
import org.repo.MovieRepository;

public class MovieService {
	public MovieRepository movieRepository;

	public MovieService(MovieRepository movieRepository) {
		this.movieRepository = movieRepository;
	}

	public Movie createMovie(String id, String title, int duration) {
		Movie movie = new Movie(id, title, duration);
		movieRepository.save(movie);
		return movie;
	}

	public Movie getMovie(String id) {
		return movieRepository.get(id);
	}
}
