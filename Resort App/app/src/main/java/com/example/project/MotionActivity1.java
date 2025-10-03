package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ViewFlipper;
import androidx.appcompat.app.AppCompatActivity;
import com.example.project.R.R;
public class MotionActivity1 extends AppCompatActivity {

    private ViewFlipper viewFlipper;
private Button bb , booking;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_motion1);

        viewFlipper = findViewById(R.id.vf);
        bb = findViewById(R.id.backButton);
        booking=findViewById(R.id.booking2);
        // Load animations
        Animation inAnim = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left);
        Animation outAnim = AnimationUtils.loadAnimation(this, android.R.anim.slide_out_right);

        viewFlipper.setInAnimation(inAnim);
        viewFlipper.setOutAnimation(outAnim);

        // Start flipping images
        viewFlipper.setFlipInterval(2000); // Change every 2 seconds
        viewFlipper.startFlipping();
        bb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MotionActivity1.this, Home.class);
                startActivity(intent);
            }
        });
        booking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MotionActivity1.this, Booking.class);
                startActivity(intent);
            }
        });
    }
}
