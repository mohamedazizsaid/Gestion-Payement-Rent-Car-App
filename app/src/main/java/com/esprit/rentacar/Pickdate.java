package com.esprit.rentacar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;


public class Pickdate extends AppCompatActivity {
    String startDate;
    String endDate;

    boolean isStartDateSelected = true; // Pour différencier la sélection entre début et fin
    String selectedDateRange;


    @Override
    protected void onCreate( Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_date);

        CalendarView calendarView = findViewById(R.id.calendarView);
        Button b1 = findViewById(R.id.confirm_button);


        // Listener pour la sélection de la date
        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
                String selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;

                if (isStartDateSelected) {
                    startDate = selectedDate;
                    isStartDateSelected = false; // Passer à la sélection de la deuxième date
                    Toast.makeText(Pickdate.this, "Date de début sélectionnée: " + startDate, Toast.LENGTH_SHORT).show();
                } else {
                    endDate = selectedDate;
                    isStartDateSelected = true; // Boucle pour la prochaine sélection
                    Toast.makeText(Pickdate.this, "Date de fin sélectionnée: " + endDate, Toast.LENGTH_SHORT).show();
                }
            }
        });

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Vérifier si selectedDate est correcte
                if (startDate == null || endDate == null) {
                    Toast.makeText(Pickdate.this, "Veuillez sélectionner les deux dates.", Toast.LENGTH_SHORT).show();
                    return;
                }
                selectedDateRange = "De la date " + startDate + " jusqu'à " + endDate;


                // Passer à l'activité suivante
                Intent checkoutInfoIntent = new Intent(Pickdate.this, Picktime.class);
                checkoutInfoIntent.putExtra("vehicleName", "Toyota Camry");
                checkoutInfoIntent.putExtra("vehicleMatt", "MT-586540");
                checkoutInfoIntent.putExtra("date", selectedDateRange);
                checkoutInfoIntent.putExtra("price", 100.00);
                startActivity(checkoutInfoIntent);
            }
        });
    }


}
