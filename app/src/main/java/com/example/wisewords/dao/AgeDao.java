package com.example.wisewords.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.wisewords.entity.Age;

import java.util.List;

@Dao
public interface AgeDao {

    @Query("SELECT * FROM ages where id =:aId")
    Age getAgeById(long aId);

    @Query("SELECT * FROM ages")
    LiveData<List<Age>> getAll();

    @Query("SELECT * FROM ages where id =:aId")
    Age getAge(long aId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Age age);

    @Query("SELECT(SELECT COUNT(*) FROM ages) == 0 ")
    boolean isEmpty();

    @Delete
    void delete(Age age);

    @Query("DELETE from ages WHERE id = :age_id")
    void delete(long age_id);
}
