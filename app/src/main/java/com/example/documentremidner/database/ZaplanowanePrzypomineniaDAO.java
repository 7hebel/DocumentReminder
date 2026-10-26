package com.example.documentremidner.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ZaplanowanePrzypomineniaDAO {

    @Insert
    long insert(ZaplanowanePrzypomineniaEntity przypomnienie);

    @Update
    void update(ZaplanowanePrzypomineniaEntity przypomnienie);

    @Delete
    void delete(ZaplanowanePrzypomineniaEntity przypomnienie);

    @Query("SELECT * FROM ZaplanowanePrzypomnienia")
    List<ZaplanowanePrzypomineniaEntity> getAll();

    @Query("SELECT * FROM ZaplanowanePrzypomnienia WHERE id = :id")
    ZaplanowanePrzypomineniaEntity getById(long id);

    @Query("SELECT * FROM ZaplanowanePrzypomnienia WHERE id_dokumentu = :idDokumentu")
    List<ZaplanowanePrzypomineniaEntity> getByDokumentId(long idDokumentu);

    @Query("DELETE FROM ZaplanowanePrzypomnienia WHERE id_dokumentu = :idDokumentu")
    void deleteByDokumentId(long idDokumentu);

    @Query("SELECT * FROM ZaplanowanePrzypomnienia WHERE status = :status")
    List<ZaplanowanePrzypomineniaEntity> getByStatus(String status);
}