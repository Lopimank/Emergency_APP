package com.example.emergency_app.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SettingsHelper
{

    private static final String PREF_NAME = "EmergencySettings";
    private static final String KEY_TIMER = "inactivity_timer";

    public static void saveTimer(Context context, int minutes)
    {

        SharedPreferences prefs =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        SharedPreferences.Editor editor = prefs.edit();

        editor.putInt(KEY_TIMER, minutes);

        editor.apply();
    }

    public static int getTimer(Context context)
    {

        SharedPreferences prefs =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        return prefs.getInt(KEY_TIMER, 15);
    }

}