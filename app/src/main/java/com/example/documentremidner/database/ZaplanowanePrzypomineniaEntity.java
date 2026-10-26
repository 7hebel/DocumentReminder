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
    public long id;

    @ColumnInfo(name = "id_dokumentu")
    public long id_dokumentu;

    @ColumnInfo(name = "data_wydania")
    public LocalDate data_wydania;

    @ColumnInfo(name = "status")
    public String status;

    public ZaplanowanePrzypomineniaEntity(
            long id_dokumentu,
            LocalDate data_wydania
    ) {
        this.id_dokumentu = id_dokumentu;
        this.data_wydania = data_wydania;
        this.status = status;
    }
}