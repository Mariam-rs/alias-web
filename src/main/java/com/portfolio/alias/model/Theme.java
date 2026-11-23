package com.portfolio.alias.model;

import java.util.List;

public class Theme {
    private final long id;
    private final String name;
    private final boolean system;
    private final List<String> words;

    public Theme(long id, String name, boolean system, List<String> words) {
        this.id = id;
        this.name = name;
        this.system = system;
        this.words = words;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isSystem() {
        return system;
    }

    public List<String> getWords() {
        return words;
    }
}
