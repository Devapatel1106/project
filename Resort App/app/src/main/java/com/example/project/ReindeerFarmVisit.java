package com.example.project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.example.project.R.R;
import androidx.appcompat.app.AppCompatActivity;

public class ReindeerFarmVisit extends AppCompatActivity {
    private Button bb,booking;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.reindeerfarmvisit);

        // Find the LinearLayout inside the ScrollView
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) LinearLayout linearLayout = findViewById(R.id.linearLayout);

        findViewById(R.id.vf);
        booking= findViewById(R.id.btn);
        // Create and add ImageViews dynamically
        int[] imageResources = {R.drawable.d, R.drawable.d1, R.drawable.d2, R.drawable.d3};

        for (int imageResource : imageResources) {
            ImageView imageView = new ImageView(this);
            imageView.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 300
            ));
            imageView.setImageResource(imageResource);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

            linearLayout.addView(imageView);

            findViewById(R.id.t1);
            findViewById(R.id.t2);
            findViewById(R.id.t3);
            findViewById(R.id.t4);
            findViewById(R.id.t5);
            findViewById(R.id.btn);
        }
        bb=findViewById(R.id.backButton);
        bb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ReindeerFarmVisit.this, Home.class);
                startActivity(intent);
            }
        });
        booking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ReindeerFarmVisit.this, Booking3.class);
                startActivity(intent);
            }
        });
    }
}