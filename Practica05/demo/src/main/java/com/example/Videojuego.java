package com.example;

public class Videojuego {
    private String titulo;
    private String releaseDate;
    private String team;
    private double rating;
    private String timesListed;
    private int reviews;
    private String genres;
    private String summary;
    private String userReviews;

    public Videojuego(String titulo, String releaseDate, String team, double rating,
                      String timesListed, int reviews, String genres, String summary,
                      String userReviews) {
        this.titulo = titulo;
        this.releaseDate = releaseDate;
        this.team = team;
        this.rating = rating;
        this.timesListed = timesListed;
        this.reviews = reviews;
        this.genres = genres;
        this.summary = summary;
        this.userReviews = userReviews;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getReleaseDate() { return releaseDate; }
    public void setReleaseDate(String releaseDate) { this.releaseDate = releaseDate; }

    public String getTeam() { return team; }
    public void setTeam(String team) { this.team = team; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public String getTimesListed() { return timesListed; }
    public void setTimesListed(String timesListed) { this.timesListed = timesListed; }

    public int getReviews() { return reviews; }
    public void setReviews(int reviews) { this.reviews = reviews; }

    public String getGenres() { return genres; }
    public void setGenres(String genres) { this.genres = genres; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getUserReviews() { return userReviews; }
    public void setUserReviews(String userReviews) { this.userReviews = userReviews; }
}
