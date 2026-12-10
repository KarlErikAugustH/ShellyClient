package com.example.shellyclient;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CoffeeActivity extends AppCompatActivity {
    CoffeController coffeController = new CoffeController();
    boolean coffeeOn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_coffee);

        setCoffeeButtonListeners();
    }

    private void setCoffeeButtonListeners() {
        LinearLayout startButton = findViewById(R.id.coffeePowerButton);

        startButton.setOnClickListener(v -> {
            if (!coffeeOn) {
                startCoffee();
            } else {
                stopCoffee();
            }
        });


        // Här lägger du kaffekokarens knapplyssnare
    }

    private void startCoffee(){
        coffeController.startCoffe();
        coffeeOn = true;
        updateCoffeeStatus();
    }

    private void stopCoffee(){
        coffeController.stopCoffe();
        coffeeOn = false;
        updateCoffeeStatus();
    }

    private void updateCoffeeStatus() {
        View powerButton = findViewById(R.id.coffeePowerButton);
        TextView powerText = findViewById(R.id.powerText);
        ImageView powerIcon = findViewById(R.id.powerIcon);

        powerButton.setSelected(coffeeOn);

        if (coffeeOn) {
            powerText.setText("STOPPA");
            powerText.setTextColor(Color.parseColor("#101110"));
            powerIcon.setColorFilter(Color.parseColor("#101110"));
        } else {
            powerText.setText("STARTA");
            powerText.setTextColor(Color.parseColor("#C8B38B"));
            powerIcon.setColorFilter(Color.parseColor("#C8B38B"));
        }
    }


}