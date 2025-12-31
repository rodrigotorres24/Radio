package com.example.pruebas.ui.theme;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.resources.Compatibility;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pruebas.R;

public class MainActivity extends AppCompatActivity {

    Button botoncero, botonuno, botondos;

    MediaPlayer mediaPlayer;

    Radio radio;

    

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new OnApplyWindowInsetsListener() {
            @NonNull
            @Override
            public WindowInsetsCompat onApplyWindowInsets(@NonNull View v, @NonNull WindowInsetsCompat insets) {

                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.right, systemBars.top, systemBars.bottom);
                return  insets;
            }
        });

        botoncero = (Button)findViewById(R.id.reanudar);
        botonuno = (Button)findViewById(R.id.stop);
        botondos = (Button)findViewById(R.id.next);



        botoncero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            

            }
        });

        botonuno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

  radio.stopRadio();

            }
        });

        botondos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

radio.Next();


            }
        });

    }

    @Override
    protected void onStop() {
        super.onStop();


    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Libera los recursos del MediaPlayer
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }

}