package com.example.moviedatabaseapp;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Map Views from activity_detail.xml
        ImageView imgPoster = findViewById(R.id.detailPosterImageView);
        TextView txtTitle = findViewById(R.id.detailTitleTextView);
        TextView txtGenre = findViewById(R.id.detailGenreTextView);
        TextView txtYear = findViewById(R.id.detailYearTextView);
        TextView txtDesc = findViewById(R.id.detailDescTextView);
        ImageButton btnBack = findViewById(R.id.backButton);

        // Get data from Intent using keys
        String title = getIntent().getStringExtra("TITLE");
        int year = getIntent().getIntExtra("YEAR", 0);
        String genre = getIntent().getStringExtra("GENRE");
        int posterResId = getIntent().getIntExtra("POSTER_ID", 0);
        String desc = getIntent().getStringExtra("DESC");

        // Bind data to UI
        txtTitle.setText(title);
        txtGenre.setText(genre);
        txtYear.setText("RELEASE: " + year);
        txtDesc.setText(desc);

        // Set poster image, use placeholder if error
        if (posterResId != 0) {
            imgPoster.setImageResource(posterResId);
        } else {
            imgPoster.setImageResource(R.drawable.placeholder_image);
        }

        // Back button to return to list
        btnBack.setOnClickListener(v -> finish());
    }
}
