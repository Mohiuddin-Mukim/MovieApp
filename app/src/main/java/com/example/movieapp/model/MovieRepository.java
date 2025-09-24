package com.example.movieapp.model;

import android.app.Application;
import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.example.movieapp.R;
import com.example.movieapp.serviceapi.MovieApiService;
import com.example.movieapp.serviceapi.RetrofitInstance;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieRepository {
    //used to abstract the data source details and provides a clean API
    // for the viewModel to fetch and manage Data
    private ArrayList<Movie> movies = new ArrayList<>();
    private MutableLiveData<List<Movie>>mutableLiveData = new MutableLiveData<List<Movie>>();
    private Application application;

    public MovieRepository(Application application) {
        this.application = application;
    }

    public MutableLiveData<List<Movie>> getMutableLiveData(){
        MovieApiService movieApiService = RetrofitInstance.getService();
        Call<Result> call = movieApiService.getPopularMovies(application.getApplicationContext().getString(R.string.api_key));
        call.enqueue(new Callback<Result>() {

            @Override
            public void onResponse(Call<Result> call, Response<Result> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Result result = response.body();
                    if (result.getResults() != null) {
                        movies = (ArrayList<Movie>) result.getResults();
                        mutableLiveData.setValue(movies);
                        Log.d("API_CALL", "API Key is valid.");
                    }
                } else if (response.code() == 401) {
                    Log.e("API_CALL", "Invalid API Key.");
                } else {
                    Log.e("API_CALL", "Error: " + response.code());
                }
            }


            @Override
            public void onFailure(Call<Result> call, Throwable throwable) {
                Log.e("API_CALL", "Failed to fetch movies: " + throwable.getMessage());

                // Check for specific error types (like network issues)
                if (throwable instanceof IOException) {
                    Log.e("API_CALL", "Network failure. Please check your internet connection.");
                } else {
                    Log.e("API_CALL", "Conversion issue or unexpected error.");
                }
            }


        });
        return mutableLiveData;
    }

}
