package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.Spinner;
import android.widget.Toast;
import com.example.project.R.R;

import androidx.appcompat.app.AppCompatActivity;

public class Booking extends AppCompatActivity {

    private Spinner activitySpinner;
    private DatePicker datePicker;
private Button bt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.booking);

        activitySpinner = findViewById(R.id.activity_spinner);
        datePicker = findViewById(R.id.date_picker);
        bt=findViewById(R.id.button);

        // List of activities for the spinner
        String[] activities = {"Villa Kaamos", "Villa Rukarinne", "Villa Yllas Arctic Lodge", "Villa Uuvana"};

        // Setting up the spinner adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, activities);
        activitySpinner.setAdapter(adapter);

        // Handling spinner selection
        activitySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) { // Ignore the first "Select Activity" option
                    String selectedActivity = parent.getItemAtPosition(position).toString();
                    Toast.makeText(Booking.this, "Selected: " + selectedActivity, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });
        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Booking.this, Booking2.class);
                startActivity(intent);
            }
        });



    }
}