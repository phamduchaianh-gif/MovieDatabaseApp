package com.example.moviedatabaseapp.adapter;

import android.content.Context;
import android.content.Intent; // THÊM DÒNG NÀY
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.moviedatabaseapp.DetailActivity; // THÊM DÒNG NÀY
import com.example.moviedatabaseapp.R;
import com.example.moviedatabaseapp.model.Movie;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieViewHolder> {
    private final List<Movie> movieList;
    private final Context context;

    public MovieAdapter(Context context, List<Movie> movieList) {
        this.context = context;
        this.movieList = movieList;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.layout_item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);
        holder.bind(movie);

        // detail clicking logic
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent convert text to detail activity
                Intent intent = new Intent(context, DetailActivity.class);

                // data finalize
                intent.putExtra("TITLE", movie.getTitle());
                intent.putExtra("YEAR", movie.getYear());
                intent.putExtra("GENRE", movie.getGenre());
                intent.putExtra("POSTER_ID", movie.getPosterResId()); // ID
                intent.putExtra("DESC", movie.getDescription());

                // start activity
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return (movieList != null) ? movieList.size() : 0;
    }
}