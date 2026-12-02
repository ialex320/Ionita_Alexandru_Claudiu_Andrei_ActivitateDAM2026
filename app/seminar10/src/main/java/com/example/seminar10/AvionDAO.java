package com.example.seminar10;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface AvionDAO {

    @Insert
    void insertAvion(Avion avion);

    @Query("SELECT * FROM Avion")
    List<Avion> getAllAvioane();

    @Update
    void update(Avion avion);

    @Delete
    void delete(Avion avion);

    @Query("SELECT * FROM Avion WHERE companie = :companie")
    List<Avion> getByCompanie(String companie);

    @Query("SELECT COUNT(*) FROM Avion")
    int getNumarAvioane();
}
