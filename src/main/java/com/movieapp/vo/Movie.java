package com.movieapp.vo;

import java.math.BigDecimal;
import java.util.List;

public class Movie {
    private int movieId;
    private String title;
    private int releaseYear;
    private BigDecimal rating;
    private String posterUrl;
    private String description;
    private int directorId;
    private String username;           // who added this movie

    // These will be filled from JOINs for display
    private String directorName;
    private List<Actor> actors;
    private List<Genre> genres;

    // Getters and setters for all fields
    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    public BigDecimal getRating() { return rating; }
    public void setRating(BigDecimal rating) { this.rating = rating; }
    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getDirectorId() { return directorId; }
    public void setDirectorId(int directorId) { this.directorId = directorId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getDirectorName() { return directorName; }
    public void setDirectorName(String directorName) { this.directorName = directorName; }
    public List<Actor> getActors() { return actors; }
    public void setActors(List<Actor> actors) { this.actors = actors; }
    public List<Genre> getGenres() { return genres; }
    public void setGenres(List<Genre> genres) { this.genres = genres; }

    public boolean hasActor(int actorId) {
        return actors != null && actors.stream().anyMatch(actor -> actor.getActorId() == actorId);
    }

    public boolean hasGenre(int genreId) {
        return genres != null && genres.stream().anyMatch(genre -> genre.getGenreId() == genreId);
    }
}
