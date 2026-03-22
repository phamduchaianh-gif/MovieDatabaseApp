package com.example.moviedatabaseapp.model;

public class Movie {
    // Attributes - generate default value to avoid NullPointerException
    private String title = "Unknown Title";
    private int year = 0;
    private String genre = "General";
    private String poster = "placeholder_image";
    private int posterResId = 0; //Poster Resource ID
    private String description = "No plot summary available for this movie.";

    // default constructor for JSON deserialization
    public Movie() {
    }

    public Movie(String title, int year, String genre, String poster, String description) {
        setTitle(title);
        setYear(year);
        setGenre(genre);
        setPoster(poster);
        setDescription(description);
    }

    //GETTERS & SETTERS
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            this.title = "Unknown Title";
        } else {
            this.title = title;
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        // unavailable year logic
        if (year < 1888 || year > 2026) {
            this.year = 0;
        } else {
            this.year = year;
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            this.genre = "General";
        } else {
            this.genre = genre;
        }
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        if (poster == null || poster.trim().isEmpty()) {
            this.poster = "placeholder_image";
        } else {
            this.poster = poster;
        }
    }

    public int getPosterResId() {
        return posterResId;
    }

    public void setPosterResId(int posterResId) {
        this.posterResId = posterResId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description != null && !description.trim().isEmpty()) {
            this.description = description;
        }
    }
}