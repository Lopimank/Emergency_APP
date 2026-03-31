package com.example.emergency_app.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

public class NotificationHelper
{

    public static final String CHANNEL_ID = "EmergencyServiceChannel";

    public static void createNotificationChannel(Context context)
    {

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
        {

            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Emergency Service",
                    NotificationManager.IMPORTANCE_LOW
            );

            channel.setDescription("Emergency monitoring service");

            NotificationManager manager =
                    context.getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);
        }

    }

}