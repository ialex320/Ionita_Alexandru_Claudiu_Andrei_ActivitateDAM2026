package com.example.modulnou_seminar4;

import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

public interface AvionDAO {

    @Insert
    void insertAvion(Avion avion);

    @Query("SELECT * FROM Avion")
    List<Avion> getAllAvioane();

    @Update
    void update(Avion avion);

    @Delete
    void delete(Avion avion);
}
