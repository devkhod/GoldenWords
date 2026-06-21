package com.example.wisewords.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.wisewords.entity.Quote;

import java.util.List;

@Dao
public interface QuoteDao {
    
    @Query("select * from quotes")
    List<Quote> getQuotes();

    @Query("select * from quotes  ORDER BY RANDOM() ")
    List<Quote> getRandQuotes();

    @Query("select count(*) from quotes where inCollection = :id")
    int getNumOfCollQuotes(long id);

    @Query("SELECT * FROM quotes q "+
            "WHERE (q.text LIKE '%' || :request || '%') ")
    List<Quote> searchQuotes(String request);

    @Query("select * from quotes  ORDER BY RANDOM() LIMIT 1")
    LiveData<Quote> getRandQuote();
    
    @Query("SELECT * FROM quotes where author_id =:authorId")
    LiveData<List<Quote>> getByAuthor(long authorId);

    @Query("SELECT * FROM quotes where age_id =:ageId")
    LiveData<List<Quote>> getByAge(long ageId);



    @Query("SELECT * FROM quotes where id =:randId")
    LiveData<Quote> getQuote(long randId);

    @Query("SELECT * FROM quotes where id =:randId")
    LiveData<Quote> getQuoteLive(long randId);

    @Query("SELECT COUNT() FROM quotes where author_id =:authId")
    int getCount(long authId);

    @Query("SELECT * FROM quotes where id =:id")
    Quote checkQuote(long id);

    @Query("SELECT * FROM quotes where in_favorites = 1")
    LiveData<List<Quote>> getFavorites();

    @Query("SELECT * FROM quotes where inCollection = :coll_id")
    LiveData<List<Quote>> getCollQuotes(long coll_id);

    @Query("select * from quotes")
    List<Quote> getAllQuotes();

    @Query("UPDATE quotes SET inCollection = :coll where id = :quote_id")
    void updateInColl(long coll,long quote_id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Quote quote);


    @Delete
    void delete(Quote quote);

    @Query("DELETE from quotes WHERE id = :quote_id")
    void deleteBiId(long quote_id);

}
