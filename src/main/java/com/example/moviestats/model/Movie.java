package com.example.moviestats.model;

public class Movie {
    private String title;
    private String director;
    private int year;
    private String genres;

    public Movie() {}

    public Movie(String title, String director, int year, String genres) {
        this.title = title;
        this.director = director;
        this.year = year;
        this.genres = genres;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getGenres() {
        return genres;
    }

    public void setGenres(String genres) {
        this.genres = genres;
    }

    @Override
    public String toString() {
        return "Title: " + this.title + ", Director: " + this.director + ", Year: " + this.year + ", Genre: " + this.genres;
    }
}
