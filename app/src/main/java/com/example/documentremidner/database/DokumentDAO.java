package com.example.documentremidner.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface DokumentDAO {

    @Insert
    void insert(DokumentEntity item);

    @Update
    void update(DokumentEntity item);

    @Delete
    void delete(DokumentEntity item);

    @Query("SELECT * FROM Dokumenty")
    List<DokumentEntity> getAll();

    @Query("DELETE FROM Dokumenty")
    void deleteAll();
}