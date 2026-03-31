package com.example.emergency_app.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.example.emergency_app.sos.SOSManager;

public class PowerButtonReceiver extends BroadcastReceiver
{

    private static int pressCount = 0;
    private static long lastPressTime = 0;

    @Override
    public void onReceive(Context context, Intent intent)
    {

        long currentTime = System.currentTimeMillis();

        if(currentTime - lastPressTime < 2000)
        {
            pressCount++;
        }
        else
        {
            pressCount = 1;
        }

        lastPressTime = currentTime;

        if(pressCount == 3)
        {
            pressCount = 0;

            SOSManager.sendSOS(context);
        }

    }

}