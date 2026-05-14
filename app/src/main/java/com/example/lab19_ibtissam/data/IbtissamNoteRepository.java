package com.example.lab19_ibtissam.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.lab19_ibtissam.data.local.IbtissamNote;
import com.example.lab19_ibtissam.data.local.IbtissamNoteDao;
import com.example.lab19_ibtissam.data.local.IbtissamNoteDatabase;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class IbtissamNoteRepository {

    private final IbtissamNoteDao daoIbtissam;
    private final LiveData<List<IbtissamNote>> toutesLesNotesIbtissam;
    private final ExecutorService executorIbtissam;

    public IbtissamNoteRepository(Application application) {
        IbtissamNoteDatabase database = IbtissamNoteDatabase.getInstanceIbtissam(application);
        daoIbtissam = database.noteDaoIbtissam();
        toutesLesNotesIbtissam = daoIbtissam.getAllNotesIbtissam();
        executorIbtissam = Executors.newSingleThreadExecutor();
    }

    public void ajouterIbtissam(IbtissamNote note) {
        executorIbtissam.execute(() -> daoIbtissam.insertIbtissam(note));
    }

    public void supprimerIbtissam(IbtissamNote note) {
        executorIbtissam.execute(() -> daoIbtissam.deleteIbtissam(note));
    }

    public void supprimerToutIbtissam() {
        executorIbtissam.execute(daoIbtissam::deleteAllNotesIbtissam);
    }

    public LiveData<List<IbtissamNote>> getToutesLesNotesIbtissam() {
        return toutesLesNotesIbtissam;
    }
}
