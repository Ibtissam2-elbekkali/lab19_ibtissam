package com.example.lab19_ibtissam.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.lab19_ibtissam.data.IbtissamNoteRepository;
import com.example.lab19_ibtissam.data.local.IbtissamNote;
import java.util.List;

public class IbtissamNoteViewModel extends AndroidViewModel {

    private final IbtissamNoteRepository depotIbtissam;
    private final LiveData<List<IbtissamNote>> toutesLesNotesIbtissam;

    public IbtissamNoteViewModel(@NonNull Application application) {
        super(application);
        depotIbtissam = new IbtissamNoteRepository(application);
        toutesLesNotesIbtissam = depotIbtissam.getToutesLesNotesIbtissam();
    }

    public void insererIbtissam(IbtissamNote note) {
        depotIbtissam.ajouterIbtissam(note);
    }

    public void supprimerIbtissam(IbtissamNote note) {
        depotIbtissam.supprimerIbtissam(note);
    }

    public void supprimerToutIbtissam() {
        depotIbtissam.supprimerToutIbtissam();
    }

    public LiveData<List<IbtissamNote>> getToutesLesNotesIbtissam() {
        return toutesLesNotesIbtissam;
    }
}
