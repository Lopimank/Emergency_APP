package com.example.emergency_app.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public class CallHelper
{

    public static void callNumber(Context context, String phoneNumber)
    {

        Intent intent = new Intent(Intent.ACTION_CALL);

        intent.setData(Uri.parse("tel:" + phoneNumber));

        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

        context.startActivity(intent);

    }

}