package com.example.seminar10;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class ListaAvioaneActivity extends AppCompatActivity {

    private List<Avion> avioane;
    private AvionAdapter adapter;
    private int idModificat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_avioane);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lv = findViewById(R.id.avioane_LV);
        avioane = MainActivity.database.avionDAO().getAllAvioane();
        adapter = new AvionAdapter(avioane, this, R.layout.avion_layout);
        lv.setAdapter(adapter);

        int total = MainActivity.database.avionDAO().getNumarAvioane();
        List<Avion> tarom = MainActivity.database.avionDAO().getByCompanie("Tarom");
        Toast.makeText(this, "Total: " + total + ", Tarom: " + tarom.size(), Toast.LENGTH_LONG).show();

        lv.setOnItemClickListener((parent, view, position, id) -> {
            idModificat = position;
            Intent intent = new Intent(this, AdaugaAvionActivity.class);
            intent.putExtra("Avion", avioane.get(position));
            startActivityForResult(intent, 209);
        });

        lv.setOnItemLongClickListener((parent, view, position, id) -> {
            SharedPreferences sp = getSharedPreferences("favorite", MODE_PRIVATE);
            int nrFavorite = sp.getInt("nrFavorite", 0);

            SharedPreferences.Editor editor = sp.edit();
            editor.putString("favorit"+ nrFavorite, avioane.get(position).toString());
            editor.putInt("nrFavorite", nrFavorite + 1);
            editor.commit();
            Toast.makeText(this, "Adaugat la favorite", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 209 && resultCode == RESULT_OK && data != null) {
            Avion avionModificat = data.getParcelableExtra("avion");
            MainActivity.database.avionDAO().update(avionModificat);
            avioane.set(idModificat, avionModificat);
            adapter.notifyDataSetChanged();
        }
    }
}