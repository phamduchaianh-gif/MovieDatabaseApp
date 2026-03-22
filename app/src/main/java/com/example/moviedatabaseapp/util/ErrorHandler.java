package com.example.moviedatabaseapp.util;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import org.json.JSONException;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ErrorHandler {
    private static final String TAG = "MovieAppError";

    // Main function to handle and route the error
    public static void handleMovieError(Context context, Throwable throwable) {
        String userMessage;

        // 1. Log the error for the developer
        logError(throwable);

        // 2. Determine the user-friendly message
        if (throwable instanceof FileNotFoundException) {
            userMessage = "Error: Movie data file not found!";
        } else if (throwable instanceof JSONException) {
            userMessage = "Error: Invalid movie data format!";
        } else if (throwable instanceof IOException) {
            userMessage = "Error: Cannot access storage or file!";
        } else {
            userMessage = "An unexpected error occurred.";
        }

        // 3. Display the message to the user
        showError(context, userMessage);
    }

    // Internal function to display Toast message
    private static void showError(Context context, String message) {
        if (context != null) {
            Toast.makeText(context, message, Toast.LENGTH_LONG).show();
        }
    }

    // Internal function to log the errors
    private static void logError(Throwable throwable) {
        Log.e(TAG, "Exception Details: ", throwable);
    }
}