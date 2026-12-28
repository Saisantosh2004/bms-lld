package org.repo;

import org.model.Movie;

import java.util.HashMap;
import java.util.Map;

public class MovieRepository {

	private final Map<String, Movie> movies;
	public MovieRepository() {
		movies = new HashMap<>();
	}

	public void save(Movie movie) {
		this.movies.put(movie.getId(), movie);
	}

	public Movie get(String id) {
		return this.movies.get(id);
	}
}
