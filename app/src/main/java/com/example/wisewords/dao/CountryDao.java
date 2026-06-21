package com.example.wisewords.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.wisewords.entity.Country;

import java.util.List;

@Dao
public interface CountryDao {
    @Query("SELECT * FROM countries ORDER BY name")
    LiveData<List<Country>> getCountries();

    @Query("SELECT * FROM countries where id =:cId")
    LiveData<Country> getCountryById(long cId);

    @Query("SELECT * FROM countries where id =:cId")
    Country getCountry(long cId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertCountry(Country country);

    @Query("SELECT * FROM countries where name LIKE '%' || :request || '%'")
    List<Country> searchCountry(String request);

    @Delete
    void delete(Country country);

    @Query("DELETE from countries WHERE id = :id")
    void delete(long id);
}
