package com.example.kartkowka;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Button lewy;
    private Button prawy;
    private Button opis;
    private ImageView zdj;

    private ArrayList<Integer> zdjecia = new ArrayList<>();
    private ArrayList<String> opisy = new ArrayList<>();

    private int aktualny = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        zdjecia.add(R.drawable.zdjecie1);
        zdjecia.add(R.drawable.zdjecie2);
        zdjecia.add(R.drawable.zdjecie3);

        opisy.add("krowa");
        opisy.add("przekaski");
        opisy.add("góry");


        lewy = findViewById(R.id.lewyID);
        prawy = findViewById(R.id.prawyID);
        opis = findViewById(R.id.opisID);
        zdj = findViewById(R.id.zdjID);

        lewy.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (aktualny > 0){
                            aktualny--;
                            aktualizowanie(aktualny);
                            opis.setText(opisy.get(aktualny));
                        }
                    }
                }
        );

        prawy.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(aktualny < zdjecia.size() - 1){
                            aktualny++;
                            aktualizowanie(aktualny);
                            opis.setText(opisy.get(aktualny));
                        }

                    }
                }
        );

        opis.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        opis.setVisibility(View.INVISIBLE);
                    }
                }
        );

    }
    private void aktualizowanie(int index){
        zdj.setImageResource(zdjecia.get(index));
        opis.setText(opisy.get(aktualny));

    }
}