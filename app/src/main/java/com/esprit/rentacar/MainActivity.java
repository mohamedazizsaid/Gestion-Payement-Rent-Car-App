package com.esprit.rentacar;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.room.Room;

import com.esprit.rentacar.database.AppDataBase;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {


    private static AppDataBase appDatabase;

    Button v ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        appDatabase = AppDataBase.getAppDatabase(this);

        setContentView(R.layout.activity_main);
        v = findViewById(R.id.b) ;

        v.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent checkoutInfoIntent = new Intent(MainActivity.this, Pickdate.class);


                startActivity(checkoutInfoIntent);
            }
        });
    }
}