package com.example.tvandroidapplication;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;

public interface TMDBService {
    @GET("movie/popular")
    Call<MovieResponse> getPopularMovies(@Query("api_key") String apiKey);

    class MovieResponse {
        @SerializedName("results")
        public List<Movie> movies;
    }
}