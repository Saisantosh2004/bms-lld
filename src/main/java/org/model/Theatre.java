package org.model;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class Theatre {
	public String id;
	public String name;
	public Map<String, Screen> screens;
	public Theatre(String id, String name) {
		this.id = id;
		this.name = name;
		this.screens = new HashMap<>();
	}

	public void addScreen(Screen screen) {
		this.screens.put(screen.getId(), screen);
	}

	public Screen getScreen(String id) {
		return this.screens.get(id);
	}
}
