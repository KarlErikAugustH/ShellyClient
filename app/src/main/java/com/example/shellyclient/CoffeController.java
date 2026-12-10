package com.example.shellyclient;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class CoffeController {

    public void startCoffe(){
        sendCommand("start");



    }

    public void stopCoffe(){
        sendCommand("stop");

    }

    private void sendCommand(String command) {
        new Thread(() -> {
            try {
                URL url = new URL("http://192.168.0.106:8000/" + command +"/coffe/");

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
}


//
//private void sendTimerToServer(int seconds) {
//    new Thread(() -> {
//        try {
//            URL url = new URL("http://192.168.0.106:8000/switch/" + seconds);
//
//            HttpURLConnection urlConnection =
//                    (HttpURLConnection) url.openConnection();
//
//            urlConnection.setRequestMethod("GET");
//
//            int responseCode = urlConnection.getResponseCode();
//
//            System.out.println("Statuskod: " + responseCode);
//
//            urlConnection.disconnect();
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }).start();
//}
//

