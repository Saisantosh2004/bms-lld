package org.service;

import org.model.Show;
import org.repo.MovieRepository;
import org.repo.ShowRepository;
import org.repo.TheatreRepository;

import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

public class ShowService {
	private ShowRepository showRepository;
	private TheatreRepository theatreRepository;
	private MovieRepository movieRepository;
	public ShowService(ShowRepository showRepository,  TheatreRepository theatreRepository, MovieRepository movieRepository) {
		this.showRepository = showRepository;
		this.theatreRepository = theatreRepository;
		this.movieRepository = movieRepository;
	}

	public Show get(String id) {
		return showRepository.getShow(id);
	}

	public Show createShow(String id, String movidId, String theatreId, String screenId, Timestamp startTime) {

		Show show = new Show(
				id,
				movieRepository.get(movidId),
				theatreRepository.get(theatreId).getScreen(screenId),
				theatreRepository.get(theatreId),
				startTime
		);
		showRepository.save(show);
		return show;
	}

	public Show getShow(String id) {
		return showRepository.getShow(id);
	}

	public List<Show> getShowsByTitle(String title) {
		return showRepository.getAllShows().stream()
				.filter(show -> show.getMovie().getName().equalsIgnoreCase(title))
				.collect(Collectors.toList());
	}

}
