package com.example.moviedatabaseapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.moviedatabaseapp.adapter.MovieAdapter;
import com.example.moviedatabaseapp.model.Movie;
import com.example.moviedatabaseapp.util.JsonUtil;
import com.example.moviedatabaseapp.util.MoviesData;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Map RecyclerView from XML
        RecyclerView recyclerView = findViewById(R.id.movieRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        try {
            // Load movies from JSON in res/raw
            MoviesData data = JsonUtil.loadMoviesdata(this, R.raw.movies);
            List<Movie> movieList = data.getMovies();

            // Error check for empty list
            if (movieList == null || movieList.isEmpty()) {
                Toast.makeText(this, "No movies found.", Toast.LENGTH_LONG).show();
            } else {
                // Set adapter to show list
                MovieAdapter adapter = new MovieAdapter(this, movieList);
                recyclerView.setAdapter(adapter);
            }

        } catch (Exception e) {
            // Catch file or parsing errors
            Log.e(TAG, "Error loading data", e);
            Toast.makeText(this, "Failed to load movie data.", Toast.LENGTH_LONG).show();
        }
    }
}