package com.example.emergency_app.services;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;

import androidx.core.app.NotificationCompat;

import com.example.emergency_app.sensors.InactivitySensorManager;

import com.example.emergency_app.R;
import com.example.emergency_app.receivers.PowerButtonReceiver;

public class PowerButtonService extends Service
{
    private InactivitySensorManager inactivityManager;
    private PowerButtonReceiver receiver;

    private static final String CHANNEL_ID = "EmergencyServiceChannel";

    @Override
    public void onCreate()
    {
        super.onCreate();

        inactivityManager = new InactivitySensorManager(this);
        startForegroundServiceNotification();

        receiver = new PowerButtonReceiver();

        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_SCREEN_ON);
        filter.addAction(Intent.ACTION_SCREEN_OFF);

        registerReceiver(receiver, filter);
    }

    private void startForegroundServiceNotification()
    {

        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("Emergency APP Active")
                .setContentText("Monitoring emergency triggers")
                .setSmallIcon(R.drawable.sos)
                .build();

        startForeground(1, notification);

    }

    @Override
    public void onDestroy()
    {
        super.onDestroy();

        unregisterReceiver(receiver);
    }

    @Override
    public IBinder onBind(Intent intent)
    {
        return null;
    }

}