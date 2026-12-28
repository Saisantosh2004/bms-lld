package org;

import org.enums.BookingStatus;
import org.enums.PaymentType;
import org.model.*;
import org.repo.BookingRepository;
import org.repo.MovieRepository;
import org.repo.ShowRepository;
import org.repo.TheatreRepository;
import org.service.BookingService;
import org.service.MovieService;
import org.service.ShowService;
import org.service.TheatreService;
import org.strategy.locking.InMemoryLockProvider;
import org.strategy.locking.LockProvider;

import java.sql.Timestamp;
import java.util.List;

public class Main {
	public static void main(String[] args) {

		//Repos
		TheatreRepository theatreRepository = new TheatreRepository();
		MovieRepository movieRepository = new MovieRepository();
		ShowRepository showRepository = new ShowRepository();
		BookingRepository bookingRepository = new BookingRepository();

		//lock
		LockProvider lockProvider = new InMemoryLockProvider();

		//services;
		TheatreService theatreService = new TheatreService(theatreRepository);
		MovieService movieService = new MovieService(movieRepository);
		ShowService showService = new ShowService(showRepository, theatreRepository, movieRepository);
		BookingService bookingService = new BookingService(bookingRepository, lockProvider);

		//create theatre and screen
		Theatre pvr = theatreService.createTheatre("t1", "PVR");
		Screen s1 = new Screen("S1");
		theatreService.addScreen("t1", s1);

		//Regular seats
		theatreService.addSeat("t1", "s1", new RegularSeat("s1-2", 500));
		theatreService.addSeat("t1", "s1", new RegularSeat("s1-3", 500));
		theatreService.addSeat("t1", "s1", new RegularSeat("s1-4", 500));
		theatreService.addSeat("t1", "s1", new RegularSeat("s1-5", 500));
		theatreService.addSeat("t1", "s1", new RegularSeat("s1-6", 500));
		theatreService.addSeat("t1", "s1", new RegularSeat("s1-7", 500));
		theatreService.addSeat("t1", "s1", new RegularSeat("s1-8", 500));

		//recliner seats
		theatreService.addSeat("t1", "s1", new ReclinerSeat("s1-10", 1000));
		theatreService.addSeat("t1", "s1", new ReclinerSeat("s1-11", 1000));

		//Movie
		Movie movie = movieService.createMovie("m1", "Doomsday", 120);
		//show
		Show show = showService.createShow("show1", "m1", "t1", "s1", new Timestamp(System.currentTimeMillis()));


		//DEMOS

		System.out.println(" === DEMO 1: Search Shows for Movie");
		List<Show> shows = showService.getShowsByTitle("Doomsday");
		shows.forEach(System.out::println);

		System.out.println(" === DEMO 2: User Books Seats");
		Booking booking1 = bookingService.createBooking("user1", show, List.of("s1-2", "s1-3"));
		bookingService.confirmBooking(booking1, PaymentType.CARD);
	}
}
