package com.example.documentremidner.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.time.LocalDate;
import java.util.List;

@Dao
public interface DokumentDAO {

    @Insert
    long insert(DokumentEntity item);

    @Update
    void update(DokumentEntity item);

    @Delete
    void delete(DokumentEntity item);

    @Query("SELECT * FROM Dokumenty")
    List<DokumentEntity> getAll();

    @Query("DELETE FROM Dokumenty")
    void deleteAll();

    @Query("SELECT * FROM Dokumenty WHERE id = :id")
    DokumentEntity getDocument(long id);

    @Query("SELECT * FROM Dokumenty WHERE data_wygasniecia > :limitDate")
    List<DokumentEntity> getDocuments_wazne(LocalDate limitDate);

    @Query("SELECT * FROM Dokumenty WHERE data_wygasniecia >= :today AND data_wygasniecia <= :limitDate")
    List<DokumentEntity> getDocuments_wygasajace(LocalDate today, LocalDate limitDate);

    @Query("SELECT * FROM Dokumenty WHERE data_wygasniecia < :today")
    List<DokumentEntity> getDocuments_przeterminowane(LocalDate today);
}
