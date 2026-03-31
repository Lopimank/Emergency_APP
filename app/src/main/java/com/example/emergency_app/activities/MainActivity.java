package com.example.emergency_app.activities;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.content.Intent;
import android.app.AlertDialog;
import android.widget.EditText;
import android.widget.TextView;

import com.example.emergency_app.utils.SettingsHelper;

import com.example.emergency_app.geofence.GeofenceManager;
import android.location.Location;
import com.example.emergency_app.utils.GPSHelper;


import com.example.emergency_app.services.PowerButtonService;
import com.example.emergency_app.utils.NotificationHelper;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.emergency_app.R;
import com.example.emergency_app.sos.SOSManager;

public class MainActivity extends AppCompatActivity
{

    private ImageButton btnSOS;
    private int sosPressCount = 0;
    private long lastPressTime = 0;
    private Button btnSetTimer;
    private TextView txtInactivityStatus;
    private TextView txtTimerValue;
    private TextView txtPowerSOS;
    private TextView txtVoiceRecord;

    private Button btnSafeZone;
    private Button btnProgramMessage;
    private Button btnVoiceRecord;
    private Button btnVoiceCommands;
    private Button btnContacts;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        NotificationHelper.createNotificationChannel(this);
        Intent serviceIntent = new Intent(this, PowerButtonService.class);
        startForegroundService(serviceIntent);

        setContentView(R.layout.activity_main);

        btnSOS = findViewById(R.id.btnSOS);
        btnSetTimer = findViewById(R.id.btnSetTimer);

        txtInactivityStatus = findViewById(R.id.txtInactivityStatus);
        txtTimerValue = findViewById(R.id.txtTimerValue);
        txtPowerSOS = findViewById(R.id.txtPowerSOS);
        txtVoiceRecord = findViewById(R.id.txtVoiceRecord);

        btnSafeZone = findViewById(R.id.btnSafeZone);
        btnProgramMessage = findViewById(R.id.btnProgramMessage);
        btnVoiceRecord = findViewById(R.id.btnVoiceRecord);
        btnVoiceCommands = findViewById(R.id.btnVoiceCommands);
        btnContacts = findViewById(R.id.btnContacts);

        btnSOS.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                long currentTime = System.currentTimeMillis();

                if(currentTime - lastPressTime < 2000)
                {
                    sosPressCount++;
                }
                else
                {
                    sosPressCount = 1;
                }

                lastPressTime = currentTime;

                if(sosPressCount == 3)
                {
                    sosPressCount = 0;

                    SOSManager.sendSOS(MainActivity.this);
                }

            }
        });

        btnSetTimer.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                showTimerDialog();
            }
        });

        btnSafeZone.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setSafeZone();
            }
        });

        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION,
                            android.Manifest.permission.ACCESS_COARSE_LOCATION},
                    LOCATION_PERMISSION_CODE);
        }

    }
    private void showTimerDialog()
    {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Set inactivity timer (minutes)");

        final EditText input = new EditText(this);

        input.setHint("10 - 30");

        builder.setView(input);

        builder.setPositiveButton("Save", new android.content.DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(android.content.DialogInterface dialog, int which)
            {

                String value = input.getText().toString();

                if(!value.isEmpty())
                {
                    int minutes = Integer.parseInt(value);

                    if(minutes >= 10 && minutes <= 30)
                    {
                        SettingsHelper.saveTimer(MainActivity.this, minutes);
                    }
                }

            }
        });

        builder.setNegativeButton("Cancel", null);

        builder.show();

    }


    private static final int LOCATION_PERMISSION_CODE = 1001;
    private void setSafeZone()
    {

        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED)
        {

            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION,
                            android.Manifest.permission.ACCESS_COARSE_LOCATION},
                    LOCATION_PERMISSION_CODE);
            return;
        }

        GPSHelper.getLocation(this, new GPSHelper.LocationCallback()
        {
            @Override
            public void onLocationResult(Location location)
            {
                if(location != null)
                {
                    double lat = location.getLatitude();
                    double lon = location.getLongitude();

                    GeofenceManager manager = new GeofenceManager(MainActivity.this);
                    manager.createGeofence(lat, lon);
                }
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults)
    {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if(requestCode == LOCATION_PERMISSION_CODE)
        {
            if(grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)
            {
                setSafeZone();
            }
            else
            {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle("Permission required");
                builder.setMessage("Location permission is required to set the safe zone.");
                builder.setPositiveButton("OK", null);
                builder.show();
            }
        }
    }

}