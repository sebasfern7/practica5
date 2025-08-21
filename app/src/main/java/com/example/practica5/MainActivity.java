package com.example.practica5;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btnEnviar;
    private TextView tvMostrar;

    protected void onCreate(Bundle savedInstanceState) {

        // Inicializa las vistas desde el layout
        super.onCreate(savedInstanceState);
        btnEnviar = findViewById(R.id.btnEnviar);
        tvMostrar = findViewById(R.id.tvMostrar);

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            Thread.sleep(6000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                tvMostrar.setText(R.string.hilo_ejecutado);
                            }
                        });
                    }
                });
                thread.start();
            }
        });
    }
}
