package com.example.tvandroidapplication;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Movie implements Serializable {
    @SerializedName("id") private int id;
    @SerializedName("title") private String title;
    @SerializedName("overview") private String overview;
    @SerializedName("poster_path") private String posterPath;
    @SerializedName("backdrop_path") private String backdropPath;

    public String getTitle() { return title; }
    public String getOverview() { return overview; }
    public String getPosterUrl() { return "https://image.tmdb.org/t/p/w500" + posterPath; }
    public String getBackdropUrl() { return "https://image.tmdb.org/t/p/original" + backdropPath; }
}