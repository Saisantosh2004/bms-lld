package org.model;

import lombok.Getter;

@Getter
public class Movie {
	public String id;
	public String name;
	public int duration;

	public Movie(String id, String name, int duration) {
		this.id = id;
		this.name = name;
		this.duration = duration;
	}
}
