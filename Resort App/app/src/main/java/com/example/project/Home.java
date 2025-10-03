package com.example.project;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.Toast;
import android.widget.ViewFlipper;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.example.project.R.R;

import java.util.Locale;

public class Home extends AppCompatActivity {

    private ViewFlipper vf1, vf2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.homepage);

        vf1 = findViewById(R.id.vf);
        vf2 = findViewById(R.id.vf2);

        // Load animations
        Animation inAnim = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left);
        Animation outAnim = AnimationUtils.loadAnimation(this, android.R.anim.slide_out_right);

        vf1.setInAnimation(inAnim);
        vf1.setOutAnimation(outAnim);
        vf1.setFlipInterval(3000);
        vf1.startFlipping();

        vf2.setInAnimation(inAnim);
        vf2.setOutAnimation(outAnim);
        vf2.setFlipInterval(3200);
        vf2.startFlipping();

        CardView myCard1 = findViewById(R.id.C1);
        CardView myCard2 = findViewById(R.id.C2);
        CardView myCard3= findViewById(R.id.C3);
        CardView myCard4= findViewById(R.id.C4);
        CardView myCard5 = findViewById(R.id.CC1);
        CardView myCard6 = findViewById(R.id.CC2);
        CardView myCard7= findViewById(R.id.CC3);
        CardView myCard8= findViewById(R.id.CC4);

        myCard1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, MotionActivity1.class);
                startActivity(intent);
            }
        });
        myCard2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, MotionActivity2.class);
                startActivity(intent);
            }
        });
        myCard3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, MotionActivity3.class);
                startActivity(intent);
            }
        });
        myCard4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, MotionActivity3.class);
                startActivity(intent);
            }
        });
        myCard5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, Aurora.class);
                startActivity(intent);
            }
        });
        myCard6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, SnowmobileSafari.class);
                startActivity(intent);
            }
        });
        myCard7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, HuskyRiding.class);
                startActivity(intent);
            }
        });
        myCard8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, ReindeerFarmVisit.class);
                startActivity(intent);
            }
        });
    }
    public void showLanguageSelection(View view) {
        String[] languages = {"English", "Español","Gujarati"};

        new AlertDialog.Builder(this)
                .setTitle("Select Language")
                .setItems(languages, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            setLocale("en");
                            break;
                        case 1:
                            setLocale("es");
                            break;
                        case 2:
                            setLocale("gu");
                            break;


                    }
                })
                .show();
    }

    private void setLocale(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources resources = getResources();
        Configuration config = resources.getConfiguration();
        config.setLocale(locale);
        resources.updateConfiguration(config, resources.getDisplayMetrics());

        // Restart activity to apply new language
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();

        Toast.makeText(this, "Language Changed", Toast.LENGTH_SHORT).show();
    }
}

