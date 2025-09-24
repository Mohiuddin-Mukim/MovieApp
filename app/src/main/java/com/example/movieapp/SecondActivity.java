package com.example.movieapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;

public class SecondActivity extends AppCompatActivity {

    WebView mWebView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Retrieve the passed title from the intent
        Intent intent = getIntent();
        String title = intent.getStringExtra("MOVIE_TITLE");

        // Initialize the WebView
        WebView mWebView = findViewById(R.id.webView);
        mWebView.getSettings().setJavaScriptEnabled(true);

        // Use the title in the loadUrl method
        if (title != null) {
            mWebView.loadUrl("https://cineb.rs/search/"); // Assuming you're using title in the URL
        }
    }
}