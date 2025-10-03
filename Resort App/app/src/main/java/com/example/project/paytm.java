package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.example.project.R.R;
import androidx.appcompat.app.AppCompatActivity;

public class paytm extends AppCompatActivity {
    private ImageView i;
    private Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.paytm); // Make sure paytm.xml exists in res/layout

        i = findViewById(R.id.my_image);      // Your clickable image
        b = findViewById(R.id.backButton);    // Your back button

        // Set listener on the ImageView
        i.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(paytm.this, Booking.class);
                startActivity(intent);
            }
        });

        // Set listener on the Button
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to Booking
                Intent intent = new Intent(paytm.this, payment.class);
                startActivity(intent);
            }
        });
    }
}
