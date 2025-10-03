package com.example.project;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.project.R.R;

public class payment extends AppCompatActivity {

    ImageView paypalLogo, googlePayLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.payment);

        paypalLogo = findViewById(R.id.paypal_logo);
        googlePayLogo = findViewById(R.id.google_pay_logo);

        paypalLogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(payment.this, "PayPal clicked!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(payment.this, paytm.class);
                startActivity(intent);
            }
        });

        googlePayLogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(payment.this, "Google Pay clicked!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(payment.this, googlepay.class);
                startActivity(intent);
            }
        });
    }
}
