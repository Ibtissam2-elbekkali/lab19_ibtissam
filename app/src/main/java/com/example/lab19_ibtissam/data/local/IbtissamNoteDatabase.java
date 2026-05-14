package com.example.lab19_ibtissam.data.local;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {IbtissamNote.class}, version = 1, exportSchema = false)
public abstract class IbtissamNoteDatabase extends RoomDatabase {

    public abstract IbtissamNoteDao noteDaoIbtissam();

    private static volatile IbtissamNoteDatabase instanceIbtissam;

    public static IbtissamNoteDatabase getInstanceIbtissam(Context context) {
        if (instanceIbtissam == null) {
            synchronized (IbtissamNoteDatabase.class) {
                if (instanceIbtissam == null) {
                    instanceIbtissam = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    IbtissamNoteDatabase.class,
                                    "base_de_donnees_ibtissam"
                            )
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return instanceIbtissam;
    }
}
