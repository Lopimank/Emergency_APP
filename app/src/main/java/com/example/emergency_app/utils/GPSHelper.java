package com.example.emergency_app.utils;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;

import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;

public class GPSHelper
{

    public interface LocationCallback
    {
        void onLocationResult(Location location);
    }

    public static void getLocation(Context context, final LocationCallback callback)
    {
        FusedLocationProviderClient client;
        client = LocationServices.getFusedLocationProviderClient(context);

        if (ActivityCompat.checkSelfPermission(context,
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)
        {
            callback.onLocationResult(null);
            return;
        }

        client.getLastLocation().addOnSuccessListener(new OnSuccessListener<Location>()
        {
            @Override
            public void onSuccess(Location location)
            {
                callback.onLocationResult(location);
            }
        });

    }

}