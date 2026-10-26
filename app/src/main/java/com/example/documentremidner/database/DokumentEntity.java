package com.example.documentremidner.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.time.LocalDate;

@Entity(tableName = "Dokumenty")
public class DokumentEntity {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public String tytul;
    public String opis;
    public String kategoria;

    public LocalDate data_wydania;
    public LocalDate data_wygasniecia;

    public DokumentEntity(
            String tytul,
            String opis,
            String kategoria,
            LocalDate data_wydania,
            LocalDate data_wygasniecia
    ) {
        this.tytul = tytul;
        this.opis = opis;
        this.kategoria = kategoria;
        this.data_wydania = data_wydania;
        this.data_wygasniecia = data_wygasniecia;
    }

    @Override
    public String toString() {
        return this.tytul;
    }
}