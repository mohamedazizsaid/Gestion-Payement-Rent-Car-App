package com.esprit.rentacar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TimePicker;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Picktime extends AppCompatActivity {

    String vehicleName;
    String vehicleMatt;
    double price;
    String date;
    String selectedTime;

    @Override
    protected void onCreate( Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_time);

        // Récupérer les extras de l'intent
        Intent intent = getIntent();
        if (intent != null) {
            vehicleName = intent.getStringExtra("vehicleName");
            vehicleMatt = intent.getStringExtra("vehicleMatt");
            price = intent.getDoubleExtra("price", 0.0);
            date = intent.getStringExtra("date");
        }

        // Liaison des widgets
        TimePicker timePicker = findViewById(R.id.timePicker);
        Button confirmButton = findViewById(R.id.confirm_button);

        // S'assurer que le TimePicker est configuré correctement (24h ou 12h mode)
        timePicker.setIs24HourView(true); // Vous pouvez définir false pour le mode 12h

        // Listener du bouton confirmer
        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Récupérer l'heure sélectionnée
                int hour = timePicker.getHour(); // Pour API 23+
                int minute = timePicker.getMinute(); // Pour API 23+

                // Formater l'heure sélectionnée
                selectedTime = String.format("%02d:%02d", hour, minute);

                // Préparer l'intent pour CheckoutInfoActivity
                Intent checkoutInfoIntent = new Intent(Picktime.this, CheckoutInfoActivity.class);
                checkoutInfoIntent.putExtra("vehicleName", vehicleName);
                checkoutInfoIntent.putExtra("vehicleMatt", vehicleMatt);
                checkoutInfoIntent.putExtra("date", date);
                checkoutInfoIntent.putExtra("time", selectedTime);
                checkoutInfoIntent.putExtra("price", price);

                // Démarrer l'activité suivante
                startActivity(checkoutInfoIntent);
            }
        });
    }
}
