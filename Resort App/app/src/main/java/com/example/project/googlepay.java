package com.example.project;



import android.content.Intent;
import android.os.Bundle;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import com.example.project.R.R;

import androidx.appcompat.app.AppCompatActivity;

public class googlepay extends AppCompatActivity {
    private ImageView i;
    private Button b;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.googlepay);
        i = findViewById(R.id.image);
        b =findViewById(R.id.backButton);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to Booking
                Intent intent = new Intent(googlepay.this, payment.class);
                startActivity(intent);
            }
        });
    }
}
