package com.example.softcondev22projecttest;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Timer;
import java.util.TimerTask;

public class bathroom extends AppCompatActivity {

    private SeekBar seekBar;
    private TextView deviceTempValue;

    private TextView roomTempValue;
    private ImageView thermometer;
    private TextView tempDescription;
    private TextView humValue;
    private int roomTemp = 0;
    private int deviceTemp = 0;
    private Button switchButton;
    private String receivedData;
    private String recData2;

    int counter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bathroom);

        switchButton = findViewById(R.id.switchButton);
        switchButton.setVisibility(View.INVISIBLE);
        switchButton.setEnabled(false);

        // Start a background thread to perform network communication
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    while(true) {
                        // Connect to the ESP32's IP address and port
                        Socket socket = new Socket("172.20.10.13", 80);

                        // Set up input stream to read data from the socket
                        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                        // Read data from the socket
                        receivedData = reader.readLine();
                        recData2 = reader.readLine();

                        // Update UI with the received data
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                roomTempValue.setText(receivedData);
                                humValue.setText(recData2);
                            }
                        });

                        // Close the socket
                        socket.close();

                        Thread.sleep(1000);
                    }

                } catch (IOException | InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();

        deviceTempValue = findViewById(R.id.deviceTempValue);
        roomTempValue = findViewById(R.id.roomTempValue);
        humValue = findViewById(R.id.humidityValue3);

        thermometer = findViewById(R.id.thermometer);
        tempDescription = findViewById(R.id.temperatureDescription);

        seekBar = findViewById(R.id.seekBar);
        seekBar.setMax(50);
        seekBar.setProgress(0);

        switchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendData();
            }
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                deviceTempValue.setText(String.valueOf(i));
                String deviceValue = deviceTempValue.getText().toString();
                String roomValue = roomTempValue.getText().toString();
                deviceTemp = Integer.parseInt(deviceValue);
                roomTemp = Integer.parseInt(roomValue);

                if (roomTemp < 15) {
                    if (deviceTemp < 15) {
                        thermometer.setImageResource(R.drawable.thermostat_blue);
                        tempDescription.setText("TEMPERATURE TOO COLD \n Adjust Temperature...");
                        switchButton.setVisibility(View.INVISIBLE);
                        switchButton.setEnabled(false);
                    } else {
                        thermometer.setImageResource(R.drawable.thermostat_green);
                        tempDescription.setText("TEMPERATURE SET APPROPRIATELY");
                        switchButton.setVisibility(View.VISIBLE);
                        switchButton.setEnabled(true);
                    }
                }

                if (roomTemp >= 15 && roomTemp < 25) {
                    thermometer.setImageResource(R.drawable.thermostat_green);
                    tempDescription.setText("TEMPERATURE SET APPROPRIATELY");
                    switchButton.setVisibility(View.VISIBLE);
                    switchButton.setEnabled(true);
                }

                if (roomTemp >= 25) {
                    if (deviceTemp >= 25) {
                        thermometer.setImageResource(R.drawable.thermostat_red);
                        tempDescription.setText("TEMPERATURE TOO HOT \n Adjust Temperature");
                        switchButton.setVisibility(View.INVISIBLE);
                        switchButton.setEnabled(false);
                    } else {
                        thermometer.setImageResource(R.drawable.thermostat_green);
                        tempDescription.setText("TEMPERATURE SET APPROPRIATELY");
                        switchButton.setVisibility(View.VISIBLE);
                        switchButton.setEnabled(true);
                    }
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

    private void sendData() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Socket socket = new Socket("172.20.10.13", 80);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write(deviceTempValue.getText().toString().getBytes());
                    outputStream.flush();
                    outputStream.close();
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}