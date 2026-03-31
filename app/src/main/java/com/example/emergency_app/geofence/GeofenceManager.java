package com.example.emergency_app.geofence;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationServices;

import java.util.Collections;

public class GeofenceManager
{

    private GeofencingClient geofencingClient;
    private Context context;

    public GeofenceManager(Context context)
    {
        this.context = context;
        geofencingClient = LocationServices.getGeofencingClient(context);
    }

    public void createGeofence(double latitude, double longitude)
    {

        if (ActivityCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED)
        {
            return;
        }

        Geofence geofence = new Geofence.Builder()
                .setRequestId("SAFE_ZONE")
                .setCircularRegion(
                        latitude,
                        longitude,
                        200
                )
                .setExpirationDuration(Geofence.NEVER_EXPIRE)
                .setTransitionTypes(Geofence.GEOFENCE_TRANSITION_EXIT)
                .build();

        GeofencingRequest request = new GeofencingRequest.Builder()
                .setInitialTrigger(GeofencingRequest.INITIAL_TRIGGER_ENTER)
                .addGeofences(Collections.singletonList(geofence))
                .build();

        geofencingClient.addGeofences(request, getPendingIntent());

    }

    private PendingIntent getPendingIntent()
    {

        Intent intent = new Intent(context, GeofenceBroadcastReceiver.class);

        return PendingIntent.getBroadcast(
                context,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE
        );

    }

}