package com.example.wisewords.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.wisewords.entity.MyCollection;

import java.util.List;

@Dao
public interface MyCollectionsDao {
    @Query("select * from my_collections order by name")
    LiveData<List<MyCollection>> getAll();

    @Query("select * from my_collections order by name")
    List<MyCollection> getColls();

    @Query("select name from my_collections order by name")
    List<String> getNames();

    @Query("select * from my_collections where name = :name")
    MyCollection getByName(String name);

    @Query("select * from my_collections where id = :id")
    MyCollection getById(long id);

    @Query("update my_collections set numOfQuotes = :num where id = :id")
    void updateNumOfQuotes(long id, int num);

    @Insert
    long insert(MyCollection mc);

    @Update
    void update(MyCollection mc);

    @Delete
    void delete(MyCollection mc);
}
