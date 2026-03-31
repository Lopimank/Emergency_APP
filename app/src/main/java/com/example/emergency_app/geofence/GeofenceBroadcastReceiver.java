package com.example.emergency_app.geofence;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.example.emergency_app.sos.SOSManager;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingEvent;

public class GeofenceBroadcastReceiver extends BroadcastReceiver
{

    @Override
    public void onReceive(Context context, Intent intent)
    {

        GeofencingEvent event = GeofencingEvent.fromIntent(intent);

        if(event.hasError())
        {
            return;
        }

        int transition = event.getGeofenceTransition();

        if(transition == Geofence.GEOFENCE_TRANSITION_EXIT)
        {
            SOSManager.sendSOS(context);
        }

    }

}