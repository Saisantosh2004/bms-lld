package org.repo;

import org.model.Theatre;

import java.util.HashMap;
import java.util.Map;

public class TheatreRepository {

	public final Map<String, Theatre> theatres;
	public TheatreRepository() {
		this.theatres = new HashMap<>();
	}

	public void save(Theatre theatre) {
		this.theatres.put(theatre.getId(), theatre);
	}

	public Theatre get(String id) {
		return this.theatres.get(id);
	}
}
