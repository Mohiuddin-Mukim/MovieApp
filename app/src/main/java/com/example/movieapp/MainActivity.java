package com.example.movieapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.annotation.SuppressLint;
import android.os.Bundle;

import com.example.movieapp.databinding.ActivityMainBinding;
import com.example.movieapp.model.Movie;
import com.example.movieapp.view.MovieAdapter;
import com.example.movieapp.viewmodel.MainActivityViewModel;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Movie> movies;
    private MovieAdapter movieAdapter;
    private SwipeRefreshLayout swipeRefreshLayout;
    private ActivityMainBinding binding;
    private MainActivityViewModel viewModel;

    @SuppressLint("ResourceAsColor")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Use DataBinding to set the layout
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);

        // Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(MainActivityViewModel.class);

        // Setup RecyclerView and Adapter
        setupRecyclerView();

        // Get popular movies when the activity is created
        getPopularMovies();

        // Initialize SwipeRefreshLayout
        swipeRefreshLayout = binding.swipeLayout;
        swipeRefreshLayout.setColorSchemeColors(R.color.black);
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                // Refresh data on swipe
                getPopularMovies();
                swipeRefreshLayout.setRefreshing(false);
            }
        });
    }

    // Method to fetch popular movies using ViewModel
    private void getPopularMovies() {
        viewModel.getAllMovies().observe(this, new Observer<List<Movie>>() {
            @Override
            public void onChanged(List<Movie> moviesFromLiveData) {
                // Update the movie list when data changes
                movies = new ArrayList<>(moviesFromLiveData);
                displayMoviesInRecyclerView();
            }
        });
    }

    // Setup RecyclerView and Adapter
    private void setupRecyclerView() {
        movies = new ArrayList<>(); // Initialize empty movie list
        movieAdapter = new MovieAdapter(this, movies); // Create adapter

        RecyclerView recyclerView = binding.recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2)); // 2 columns in grid layout
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(movieAdapter); // Set the adapter to RecyclerView
    }

    // Refresh the RecyclerView when new data is fetched
    private void displayMoviesInRecyclerView() {
        movieAdapter.setMovieList(movies); // Update adapter with new data
        movieAdapter.notifyDataSetChanged(); // Notify adapter to refresh the RecyclerView
    }
}