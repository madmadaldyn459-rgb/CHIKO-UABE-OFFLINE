package com.chiko.uabe.offline;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Toast;
import android.util.Log;

import com.chiko.uabe.offline.databinding.ActivityMainBinding;

import com.chaquo.python.Python;
import com.chaquo.python.android.AndroidPlatform;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        try {
            if (!Python.isStarted()) {
                Python.start(new AndroidPlatform(this));
            }

            Python py = Python.getInstance();

            String message = py.getModule("hello")
                    .callAttr("get_message")
                    .toString();

            Toast.makeText(this, message, Toast.LENGTH_LONG).show();

        } catch (Throwable e) {
            Log.e("CHIKO_ERROR", "Python Error", e);

            Toast.makeText(
                this,
                "ERROR: " + e.getClass().getSimpleName()
                    + ": " + e.getMessage(),
                Toast.LENGTH_LONG
            ).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}