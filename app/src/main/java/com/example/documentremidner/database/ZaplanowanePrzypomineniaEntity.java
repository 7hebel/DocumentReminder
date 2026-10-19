package com.example.documentremidner.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;
import androidx.room.ColumnInfo;

import java.time.LocalDate;

@Entity(
        tableName = "ZaplanowanePrzypomnienia",
        foreignKeys = {
                @ForeignKey(
                        entity = DokumentEntity.class,
                        parentColumns = "id",
                        childColumns = "id_dokumentu",
                        onDelete = ForeignKey.CASCADE
                )
        }
)
public class ZaplanowanePrzypomineniaEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "id_dokumentu")
    public int id_dokumentu;

    @ColumnInfo(name = "data_wydania")
    public LocalDate data_wydania;

    @ColumnInfo(name = "status")
    public String status;

    public ZaplanowanePrzypomineniaEntity(
            int id_dokumentu,
            LocalDate data_wydania,
            String status
    ) {
        this.id_dokumentu = id_dokumentu;
        this.data_wydania = data_wydania;
        this.status = status;
    }
}