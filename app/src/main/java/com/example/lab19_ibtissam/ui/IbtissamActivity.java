package com.example.lab19_ibtissam.ui;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.lab19_ibtissam.R;
import com.example.lab19_ibtissam.data.local.IbtissamNote;
import com.example.lab19_ibtissam.viewmodel.IbtissamNoteViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class IbtissamActivity extends AppCompatActivity {

    private IbtissamNoteViewModel viewModelIbtissam;
    private TextInputEditText etTitreIbtissam;
    private TextInputEditText etDescriptionIbtissam;
    private MaterialButton btnAjouterIbtissam;
    private MaterialButton btnSupprimerToutIbtissam;
    private IbtissamNoteAdapter adapterIbtissam;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTitreIbtissam = findViewById(R.id.etTitreIbtissam);
        etDescriptionIbtissam = findViewById(R.id.etDescriptionIbtissam);
        btnAjouterIbtissam = findViewById(R.id.btnAjouterIbtissam);
        btnSupprimerToutIbtissam = findViewById(R.id.btnSupprimerToutIbtissam);

        RecyclerView recyclerView = findViewById(R.id.recyclerViewIbtissam);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        adapterIbtissam = new IbtissamNoteAdapter();
        recyclerView.setAdapter(adapterIbtissam);

        viewModelIbtissam = new ViewModelProvider(this).get(IbtissamNoteViewModel.class);
        viewModelIbtissam.getToutesLesNotesIbtissam().observe(this, notes -> {
            adapterIbtissam.setNotesIbtissam(notes);
        });

        btnAjouterIbtissam.setOnClickListener(v -> {
            String titre = etTitreIbtissam.getText().toString().trim();
            String description = etDescriptionIbtissam.getText().toString().trim();

            if (titre.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Ibtissam, remplis tout !", Toast.LENGTH_SHORT).show();
                return;
            }

            viewModelIbtissam.insererIbtissam(new IbtissamNote(titre, description));
            etTitreIbtissam.setText("");
            etDescriptionIbtissam.setText("");
            Toast.makeText(this, "Note d'Ibtissam ajoutée", Toast.LENGTH_SHORT).show();
        });

        btnSupprimerToutIbtissam.setOnClickListener(v -> {
            viewModelIbtissam.supprimerToutIbtissam();
            Toast.makeText(this, "Toutes les notes ont été supprimées", Toast.LENGTH_SHORT).show();
        });

        adapterIbtissam.setOnItemLongClickListenerIbtissam(note -> {
            viewModelIbtissam.supprimerIbtissam(note);
            Toast.makeText(this, "Note supprimée", Toast.LENGTH_SHORT).show();
        });
    }
}
