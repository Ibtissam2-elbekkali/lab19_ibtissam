package com.example.lab19_ibtissam.data.local;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "table_notes_ibtissam")
public class IbtissamNote {

    @PrimaryKey(autoGenerate = true)
    private int idIbtissam;

    private String titreIbtissam;
    private String descriptionIbtissam;

    public IbtissamNote(String titreIbtissam, String descriptionIbtissam) {
        this.titreIbtissam = titreIbtissam;
        this.descriptionIbtissam = descriptionIbtissam;
    }

    public int getIdIbtissam() {
        return idIbtissam;
    }

    public void setIdIbtissam(int idIbtissam) {
        this.idIbtissam = idIbtissam;
    }

    public String getTitreIbtissam() {
        return titreIbtissam;
    }

    public void setTitreIbtissam(String titreIbtissam) {
        this.titreIbtissam = titreIbtissam;
    }

    public String getDescriptionIbtissam() {
        return descriptionIbtissam;
    }

    public void setDescriptionIbtissam(String descriptionIbtissam) {
        this.descriptionIbtissam = descriptionIbtissam;
    }
}
