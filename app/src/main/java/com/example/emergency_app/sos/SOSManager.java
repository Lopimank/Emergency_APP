package com.example.emergency_app.sos;

import android.content.Context;
import android.location.Location;

import com.example.emergency_app.models.EmergencyContact;
import com.example.emergency_app.utils.GPSHelper;
import com.example.emergency_app.utils.SMSHelper;
import android.content.Intent;
import com.example.emergency_app.activities.EmergencyCountdownActivity;

import java.util.ArrayList;

public class SOSManager
{

    public static void sendSOS(final Context context)
    {

        GPSHelper.getLocation(context, new GPSHelper.LocationCallback()
        {
            @Override
            public void onLocationResult(Location location)
            {

                double latitude = 0;
                double longitude = 0;

                if(location != null)
                {
                    latitude = location.getLatitude();
                    longitude = location.getLongitude();
                }

                String mapsLink =
                        "https://maps.google.com/?q=" + latitude + "," + longitude;

                String message =
                        "EMERGENCY! I need help.\nMy location:\n" + mapsLink;

                ArrayList<EmergencyContact> contacts =
                        new ArrayList<EmergencyContact>();

                contacts.add(new EmergencyContact("Mom","0711111111"));
                contacts.add(new EmergencyContact("Dad","0722222222"));
                contacts.add(new EmergencyContact("Friend","0733333333"));

                int i;

                for(i = 0; i < contacts.size(); i++)
                {
                    SMSHelper.sendSMS(contacts.get(i).getPhone(), message);
                }

                Intent intent = new Intent(context, EmergencyCountdownActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);

            }
        });

    }

}