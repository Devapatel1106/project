package com.example.project;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import com.example.project.R.R;

import androidx.appcompat.app.AppCompatActivity;

public class Booking2 extends AppCompatActivity {

    private TextView checkOutDate;
    private DatePicker datePicker;
    private Button button,booking,btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.booking2); // Make sure activity_main is your XML file name

        // Initialize views
        checkOutDate = findViewById(R.id.checkOutDate);
        datePicker = findViewById(R.id.date_picker);
        button = findViewById(R.id.button);
        booking=findViewById(R.id.button);
btn= findViewById(R.id.button);
        // Set a listener for the button click
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get the selected date from DatePicker
                int day = datePicker.getDayOfMonth();
                int month = datePicker.getMonth();
                int year = datePicker.getYear();

                // Format the selected date
                String selectedDate = day + "/" + (month + 1) + "/" + year;

                // Update the TextView to display the selected date
                checkOutDate.setText("Selected check-out date: " + selectedDate);
            }
        });
        booking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Booking2.this, Home.class);
                startActivity(intent);
            }
        });
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Booking2.this, payment.class);
                startActivity(intent);
            }
        });

    }
}
