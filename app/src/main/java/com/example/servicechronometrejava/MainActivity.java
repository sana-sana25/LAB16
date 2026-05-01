package com.example.servicechronometrejava;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvTemps;
    private Button btnStart, btnStop;

    private ChronometreService chronometreService;
    private boolean isBound = false;

    private Handler handler = new Handler();

    private final ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            ChronometreService.LocalBinder binder =
                    (ChronometreService.LocalBinder) service;

            chronometreService = binder.getService();
            isBound = true;


            tvTemps.setText(chronometreService.getTempsFormate());


            updateUI();
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            isBound = false;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTemps = findViewById(R.id.tvTemps);
        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);

        btnStart.setOnClickListener(v -> startChronoService());
        btnStop.setOnClickListener(v -> stopChronoService());
    }

    // 🔥 IMPORTANT : reconnecte automatiquement
    @Override
    protected void onStart() {
        super.onStart();

        Intent intent = new Intent(this, ChronometreService.class);
        bindService(intent, connection, Context.BIND_AUTO_CREATE);
    }

    @Override
    protected void onStop() {
        super.onStop();

        if (isBound) {
            unbindService(connection);
            isBound = false;
        }
    }

    private void startChronoService() {
        Intent intent = new Intent(this, ChronometreService.class);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }

        bindService(intent, connection, Context.BIND_AUTO_CREATE);
    }

    private void stopChronoService() {
        Intent intent = new Intent(this, ChronometreService.class);
        intent.setAction("STOP");

        // 🔥 IMPORTANT : envoyer l'intent au service
        startService(intent);

        if (isBound) {
            unbindService(connection);
            isBound = false;
        }

        tvTemps.setText("00:00");
    }

    private void updateUI() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (isBound && chronometreService != null) {
                    tvTemps.setText(chronometreService.getTempsFormate());
                }
                handler.postDelayed(this, 1000);
            }
        }, 1000);
    }
}