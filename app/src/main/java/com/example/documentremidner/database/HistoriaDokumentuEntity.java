package com.example.documentremidner.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;
import androidx.room.ColumnInfo;

import java.time.LocalDate;

@Entity(
        tableName = "HistoriaDokumentu",
        foreignKeys = {
                @ForeignKey(
                        entity = DokumentEntity.class,
                        parentColumns = "id",
                        childColumns = "idDokumentu",
                        onDelete = ForeignKey.CASCADE
                )
        }
)
public class HistoriaDokumentuEntity {

    @PrimaryKey(autoGenerate = true)
    public long id;

    @ColumnInfo(name = "idDokumentu")
    public long idDokumentu;

    @ColumnInfo(name = "Data_zmiany")
    public LocalDate dataZmiany;

    @ColumnInfo(name = "Tresc_zmiany")
    public String trescZmiany;

    public HistoriaDokumentuEntity(
            long idDokumentu,
            LocalDate dataZmiany,
            String trescZmiany
    ) {
        this.idDokumentu = idDokumentu;
        this.dataZmiany = dataZmiany;
        this.trescZmiany = trescZmiany;
    }
}