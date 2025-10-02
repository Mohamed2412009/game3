package com.example.two;

import  android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button btnU, btnD, btnR, btnL;

    private ImageView img;

    private TextView tvcount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        tvcount = findViewById(R.id.textView);
        btnU = findViewById(R.id.button);
        btnD = findViewById(R.id.button4);
        btnR = findViewById(R.id.button3);
        btnL = findViewById(R.id.button2);
        img = findViewById(R.id.imageView);
        int[] count = {5};

        btnU.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setY(img.getY() +- 30);
                if(img.getY()==-40)
                    count[0]--;
                tvcount.setText(count[0] + "");
                    img.setImageResource(R.drawable.ic_launcher_background);
            }
        });
        btnD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setY(img.getY() + 30);
                if(img.getY()>810)
                    count[0]--;
                tvcount.setText(count[0] + "");
                    img.setImageResource(R.drawable.ic_launcher_background);


            }
        });

        btnL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setX(img.getX() +- 30);
                if(img.getX()<-50)
                    count[0]--;
                tvcount.setText(count[0] + "");
                    img.setImageResource(R.drawable.ic_launcher_background);

            }
        });
        btnR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setX(img.getX() +30);
                if(img.getX()>780) {
                    count[0]--;
                    tvcount.setText(count[0] + "");
                    img.setImageResource(R.drawable.ic_launcher_background);
                }
                Toast.makeText(MainActivity.this, img.getX() + "", Toast.LENGTH_SHORT).show();

            }
        });















    }
}
