package com.example.moviedatabaseapp.util;

import com.example.moviedatabaseapp.model.Movie;

import java.util.List;

public class MoviesData {
    private List<Movie> movies;

    // getter and setter
    public List<Movie> getMovies(){
        return movies;
    }

    public void setMovies(List<Movie> movies){
        this.movies = movies;
    }
}
