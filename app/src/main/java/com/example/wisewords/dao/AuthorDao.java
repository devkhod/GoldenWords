package com.example.wisewords.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.wisewords.entity.Author;

import java.util.List;

@Dao
public interface AuthorDao {
    @Query("SELECT id FROM authors where name_short =:aName")
    LiveData<Long> getId(String aName);

    @Query("SELECT * FROM authors")
    LiveData<List<Author>> getAll();

    @Query("SELECT * FROM authors where id =:a_id")
    Author getById(long a_id);

    @Query("SELECT * FROM authors where name_short =:name")
    Author getByName(String name);

    @Query("SELECT * FROM authors where id =:a_id")
    Author getAuthor(long a_id);

    @Query("SELECT * FROM authors where countryId =:c_id")
    LiveData<List<Author>> getByCountry(long c_id);

    @Query("SELECT * FROM authors where ageId =:a_id")
    LiveData<List<Author>> getByAge(long a_id);

    @Query("SELECT * FROM authors where name_short LIKE '%'||:str||'%'")
    LiveData<List<Author>> search(String str);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertAuthor(Author author);

    @Query("SELECT * FROM authors where name_short LIKE '%' || :request || '%'")
    List<Author> searchAuthor(String request);

    @Delete
    void delete(Author author);

    @Query("DELETE from authors")
    void deleteAll();
    @Update
    void update(Author author);
}
