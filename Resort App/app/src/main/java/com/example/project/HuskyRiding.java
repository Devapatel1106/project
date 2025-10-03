package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.example.project.R.R;
import androidx.appcompat.app.AppCompatActivity;
import com.example.project.R.R;
public class HuskyRiding extends AppCompatActivity {

    private ViewFlipper viewFlipper;
    private Button bookNowButton;
    private Button bb,booking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.huskyriding); // Ensure this matches your XML filename
        booking= findViewById(R.id.btn);
        // Initialize ViewFlipper
        viewFlipper = findViewById(R.id.vf);
        viewFlipper.setFlipInterval(3000); // 3 seconds per image
        viewFlipper.startFlipping();

        // Initialize Book Now button
        bookNowButton = findViewById(R.id.btn);
        bb=findViewById(R.id.backButton);
        bb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HuskyRiding.this, Home.class);
                startActivity(intent);
            }
        });
        booking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HuskyRiding.this, Booking3.class);
                startActivity(intent);
            }
        });
    }
}

