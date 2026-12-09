package com.example.seminar10;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class AdaugaAvionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_avion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (getIntent().hasExtra("Avion")) {
            Avion avion = getIntent().getParcelableExtra("Avion");
            EditText modelET = findViewById(R.id.model_ET);
            EditText nrLocuriET = findViewById(R.id.nrLocuri_ET);
            modelET.setText(avion.getModelAvion());
            nrLocuriET.setText(String.valueOf(avion.getNrLocuri()));
        }
    }

    public void salveazaAvion(View view) {
        EditText etModel = findViewById(R.id.model_ET);
        EditText etNrLocuri = findViewById(R.id.nrLocuri_ET);
        Spinner spCompanie = findViewById(R.id.companie_SP);
        RadioGroup rgTip = findViewById(R.id.tip_RG);
        CheckBox cbWifi = findViewById(R.id.wifi_CB);
        Switch swServiciu = findViewById(R.id.serviciu_SW);
        RatingBar rbRating = findViewById(R.id.rating_RB);

        String model = etModel.getText().toString().trim();
        if (model.isEmpty()) {
            etModel.setError("Introduceti modelul!");
            return;
        }

        String textLocuri = etNrLocuri.getText().toString().trim();
        if (textLocuri.isEmpty()) {
            etNrLocuri.setError("Introduceti numarul de locuri!");
            return;
        }
        int nrLocuri = Integer.parseInt(textLocuri);

        String companie = spCompanie.getSelectedItem().toString();

        RadioButton rbTip = findViewById(rgTip.getCheckedRadioButtonId());
        String tip = rbTip.getText().toString();

        boolean areWifi = cbWifi.isChecked();
        boolean esteInServiciu = swServiciu.isChecked();
        float rating = rbRating.getRating();

        Avion avion = new Avion(model, companie, nrLocuri, tip, areWifi, esteInServiciu, rating);

        if (getIntent().hasExtra("Avion")) {
            Avion vechi = getIntent().getParcelableExtra("Avion");
            avion.setId(vechi.getId());
            Intent it = new Intent();
            it.putExtra("avion", avion);
            setResult(RESULT_OK, it);
        } else {
            MainActivity.database.avionDAO().insertAvion(avion);
            salveazaInFisier(avion);
        }
        finish();
    }

    private void salveazaInFisier(Avion avion)
    {
        FileOutputStream fos;
        try {
            fos = openFileOutput("fisier", MODE_APPEND);
            fos.write((avion.toString() + "\n").getBytes());
            fos.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}