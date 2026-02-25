package com.example.helloworld;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Create a simple TextView programmatically
        TextView textView = new TextView(this);
        textView.setText("Hello World!");
        textView.setTextSize(24);
        textView.setPadding(50, 50, 50, 50);

        setContentView(textView);
    }
}
