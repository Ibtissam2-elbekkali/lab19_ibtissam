package com.example.lab19_ibtissam.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface IbtissamNoteDao {

    @Insert
    void insertIbtissam(IbtissamNote note);

    @Delete
    void deleteIbtissam(IbtissamNote note);

    @Query("DELETE FROM table_notes_ibtissam")
    void deleteAllNotesIbtissam();

    @Query("SELECT * FROM table_notes_ibtissam ORDER BY idIbtissam DESC")
    LiveData<List<IbtissamNote>> getAllNotesIbtissam();
}
