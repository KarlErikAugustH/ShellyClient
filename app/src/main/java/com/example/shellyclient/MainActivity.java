package com.example.shellyclient;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setTimerButtonListener();
        setCoffeeButtonListener();
    }


    public void setTimerButtonListener() {
        Button button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText input = findViewById(R.id.inputTimer);
                System.out.println(input.getText());
                sendTimerToServer(Integer.parseInt(input.getText().toString()));
            }
        });



    }

    private void sendTimerToServer(int seconds) {
        new Thread(() -> {
            try {
                URL url = new URL("http://192.168.0.106:8000/switch/" + seconds);

                HttpURLConnection urlConnection =
                        (HttpURLConnection) url.openConnection();

                urlConnection.setRequestMethod("GET");

                int responseCode = urlConnection.getResponseCode();

                System.out.println("Statuskod: " + responseCode);

                urlConnection.disconnect();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void setCoffeeButtonListener() {
        Button coffeeButton = findViewById(R.id.coffeeButton);

        coffeeButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    CoffeeActivity.class
            );

            startActivity(intent);
        });
    }


}