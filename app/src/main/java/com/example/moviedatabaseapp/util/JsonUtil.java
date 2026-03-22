package com.example.moviedatabaseapp.util;

import android.content.Context;
import android.util.Log;
import com.example.moviedatabaseapp.model.Movie;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtil {
    private static final String TAG = "JsonUtil";

    // Load and Parse movie data from JSON file
    public static MoviesData loadMoviesdata(Context context, int resourceID) throws IOException, JSONException {
        try {
            // Read JSON contents from file
            String jsonContent = readJsonFile(context, resourceID);

            // Parse into JSON Array
            JSONArray moviesArray = new JSONArray(jsonContent);

            // Create container and list
            MoviesData moviesData = new MoviesData();
            List<Movie> movies = new ArrayList<>();

            for (int i = 0; i < moviesArray.length(); i++) {
                try {
                    JSONObject movieJson = moviesArray.getJSONObject(i);
                    Movie movie = new Movie();

                    // Check Title - use optString for safety
                    movie.setTitle(movieJson.optString("title", "Unknown Title"));

                    // Check Year - handle String/Double/Int types
                    if (movieJson.has("year") && !movieJson.isNull("year")) {
                        String yearStr = movieJson.optString("year", "0");
                        try {
                            // Convert to Double then Int to avoid 1972.5 error
                            double yearDouble = Double.parseDouble(yearStr);
                            movie.setYear((int) yearDouble);
                        } catch (NumberFormatException e) {
                            movie.setYear(0); // If "nineteen-ninety-four", set to 0
                        }
                    }

                    // Check Genre
                    movie.setGenre(movieJson.optString("genre", "General"));

                    // Check Poster & Resource ID
                    String posterName = movieJson.optString("poster", "placeholder_image");
                    movie.setPoster(posterName);

                    // Find ID in drawable
                    int resId = context.getResources().getIdentifier(
                            posterName, "drawable", context.getPackageName());
                    movie.setPosterResId(resId);

                    // Check Description
                    movie.setDescription(movieJson.optString("description", "No summary."));

                    // Avoid adding empty objects
                    if (!movie.getTitle().equals("Unknown Title")) {
                        movies.add(movie);
                    }

                } catch (Exception e) {
                    Log.e(TAG, "Skip invalid movie at index " + i, e);
                }
            }

            // Bind list to container
            moviesData.setMovies(movies);
            return moviesData;

        } catch (JSONException e) {
            Log.e(TAG, "JSON Structure error.", e);
            throw e;
        }
    }

    // Read JSON file utility
    private static String readJsonFile(Context context, int resourceID) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        try (InputStream inputStream = context.getResources().openRawResource(resourceID);
             BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line);
            }
        } catch (IOException e) {
            Log.e(TAG, "Error reading file.", e);
            throw e;
        }
        return stringBuilder.toString();
    }
}