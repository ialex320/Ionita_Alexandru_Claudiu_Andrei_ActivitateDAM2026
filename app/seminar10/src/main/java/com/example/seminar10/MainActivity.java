package com.example.seminar10;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

import kotlin.TuplesKt;

public class MainActivity extends AppCompatActivity {
    public static AvionDatabase database;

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

        database = Room.databaseBuilder(
                this, AvionDatabase.class, "AvionDatabase").allowMainThreadQueries().build();
    }

    public void selectMethod(View view)
    {
        List<Avion> avioane = database.avionDAO().getAllAvioane();
        Toast.makeText(this, avioane.toString(), Toast.LENGTH_SHORT).show();
    }

    public void insertMethods(View view)
    {
        Avion avion = new Avion("737", "Boeing", 100, "Comercial", true, true, 5);
        database.avionDAO().insertAvion(avion);
        Toast.makeText(this, "Avion inserat", Toast.LENGTH_SHORT).show();
    }

    public void adaugaAvion(View view) {
        Intent it = new Intent(this, AdaugaAvionActivity.class);
        startActivity(it);
    }

    public void afiseazaLista(View view) {
        Intent it = new Intent(this, ListaAvioaneActivity.class);
        startActivity(it);
    }

    public void citesteDinFisier(View view)
    {
        try {
            FileInputStream fis = openFileInput("fisier");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader reader = new BufferedReader(isr);
            String mesaj = "";
            String linie = reader.readLine();
            while (linie != null) {
                mesaj = mesaj + linie + "\n";
                linie = reader.readLine();
            }
            Toast.makeText(this, mesaj, Toast.LENGTH_LONG).show();
            fis.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deschideFavorite(View view)
    {
        Intent it = new Intent(this, FavoriteActivity.class);
        startActivity(it);
    }
}