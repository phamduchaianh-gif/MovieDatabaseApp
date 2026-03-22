package com.example.moviedatabaseapp.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.moviedatabaseapp.R;
import com.example.moviedatabaseapp.model.Movie;

public class MovieViewHolder extends RecyclerView.ViewHolder {
    private final TextView titleTextView, yearTextView, genreTextView;
    private final ImageView posterImageView;

    public MovieViewHolder(@NonNull View itemView) {
        super(itemView);
        // Map IDs from layout_item_movie.xml
        titleTextView = itemView.findViewById(R.id.titleTextView);
        yearTextView = itemView.findViewById(R.id.yearTextView);
        genreTextView = itemView.findViewById(R.id.genreTextView);
        posterImageView = itemView.findViewById(R.id.posterImageView);
    }

    public void bind(Movie movie) {
        // 1. Handle title (Fallback to "Unknown" if null/empty)
        if (movie.getTitle() == null || movie.getTitle().trim().isEmpty()) {
            titleTextView.setText("Unknown Title");
        } else {
            titleTextView.setText(movie.getTitle());
        }

        // 2. Handle genre (Using ternary operator for cleaner code)
        genreTextView.setText(movie.getGenre() != null ? movie.getGenre() : "General");

        // 3. Handle year processing (Check for invalid or negative years)
        if (movie.getYear() <= 0) {
            yearTextView.setText("Year: N/A");
        } else {
            yearTextView.setText("Year: " + movie.getYear());
        }

        // 4. Poster drawing logic
        // We use the ResId calculated in JsonUtil to avoid NullPointerException
        int resID = movie.getPosterResId();

        if (resID != 0) {
            // Found a matching image in drawable
            posterImageView.setImageResource(resID);
        } else {
            // Fallback to placeholder if image name is missing or wrong
            posterImageView.setImageResource(R.drawable.placeholder_image);
        }
    }
}