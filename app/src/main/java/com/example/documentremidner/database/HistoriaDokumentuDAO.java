package com.example.documentremidner.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;

import java.util.List;

@Dao
public interface HistoriaDokumentuDAO {

    @Insert
    long insert(HistoriaDokumentuEntity historia);

    @Update
    void update(HistoriaDokumentuEntity historia);

    @Delete
    void delete(HistoriaDokumentuEntity historia);

    @Query("SELECT * FROM HistoriaDokumentu ORDER BY Data_zmiany DESC")
    List<HistoriaDokumentuEntity> getAll();

    @Query("SELECT * FROM HistoriaDokumentu WHERE id = :id")
    HistoriaDokumentuEntity getById(long id);

    @Query("SELECT * FROM HistoriaDokumentu WHERE idDokumentu = :idDokumentu ORDER BY Data_zmiany DESC")
    List<HistoriaDokumentuEntity> getByDokumentId(long idDokumentu);

    @Query("DELETE FROM HistoriaDokumentu WHERE idDokumentu = :idDokumentu")
    void deleteByDokumentId(long idDokumentu);
}