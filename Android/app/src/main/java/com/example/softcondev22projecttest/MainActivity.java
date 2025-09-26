package com.example.softcondev22projecttest;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    private ImageView bathroomButton;
    private ImageView bedroomButton;
    private ImageView livingroomButton;
    private ImageView kitchenButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bathroomButton = findViewById(R.id.bathroomButton);
        bedroomButton = findViewById(R.id.bedroomButton);
        livingroomButton = findViewById(R.id.livingRoomButton);
        kitchenButton = findViewById(R.id.kitchenButton);

        bathroomButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, bathroom.class);
                startActivity(i);
            }
        });

        bedroomButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, bathroom.class);
                startActivity(i);
            }
        });

        livingroomButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, bathroom.class);
                startActivity(i);
            }
        });

        kitchenButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, bathroom.class);
                startActivity(i);
            }
        });
    }
}