package com.example.emergency_app.utils;

import android.telephony.SmsManager;

public class SMSHelper
{

    public static void sendSMS(String phone, String message)
    {
        SmsManager smsManager = SmsManager.getDefault();
        smsManager.sendTextMessage(phone, null, message, null, null);
    }

}