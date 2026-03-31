package com.example.emergency_app.activities;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.emergency_app.R;
import com.example.emergency_app.utils.CallHelper;

public class EmergencyCountdownActivity extends AppCompatActivity
{

    private TextView txtCountdown;
    private Button btnCancel;

    private CountDownTimer timer;

    private String emergencyNumber = "0711111111";

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_countdown);

        txtCountdown = findViewById(R.id.txtCountdown);
        btnCancel = findViewById(R.id.btnCancel);

        startCountdown();

        btnCancel.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                cancelSOS();
            }
        });

    }

    private void startCountdown()
    {

        timer = new CountDownTimer(10000,1000)
        {

            public void onTick(long millisUntilFinished)
            {
                long seconds = millisUntilFinished / 1000;

                txtCountdown.setText("Calling in " + seconds + " seconds");
            }

            public void onFinish()
            {
                CallHelper.callNumber(EmergencyCountdownActivity.this, emergencyNumber);
                finish();
            }

        };

        timer.start();

    }

    private void cancelSOS()
    {

        if(timer != null)
        {
            timer.cancel();
        }

        finish();

    }

}