package com.example.playconnect;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;


/** @noinspection ALL*/
@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(new Runnable()
        {
            @Override
            public void run()
            {
                Intent Home = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(Home);
            }
        }, 5000);
    }
}