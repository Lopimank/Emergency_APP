package com.example.emergency_app.sensors;

import com.example.emergency_app.utils.SettingsHelper;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

import com.example.emergency_app.sos.SOSManager;

public class InactivitySensorManager implements SensorEventListener
{

    private SensorManager sensorManager;

    private long lastMovementTime;

    private Context context;
    private long inactivityLimit;

    public InactivitySensorManager(Context context)
    {

        this.context = context;

        int minutes = SettingsHelper.getTimer(context);

        inactivityLimit = minutes * 60 * 1000;

        sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);

        Sensor accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);

        lastMovementTime = System.currentTimeMillis();

    }

    @Override
    public void onSensorChanged(SensorEvent event)
    {

        float x = event.values[0];
        float y = event.values[1];
        float z = event.values[2];

        float movement = Math.abs(x) + Math.abs(y) + Math.abs(z);

        if(movement > 1.5)
        {
            lastMovementTime = System.currentTimeMillis();
        }

        long currentTime = System.currentTimeMillis();

        if(currentTime - lastMovementTime > inactivityLimit)
        {

            SOSManager.sendSOS(context);

            lastMovementTime = currentTime;
        }

    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy)
    {

    }

}