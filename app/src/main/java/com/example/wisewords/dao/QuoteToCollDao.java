package com.example.wisewords.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.wisewords.entity.QuoteToCollection;

import java.util.List;

@Dao
public interface QuoteToCollDao {
    @Query("select quote_id from quote_to_coll where coll_id = :id")
    List<Long> getQuoteIds(long id);

    @Query("select coll_id from quote_to_coll where quote_id = :id")
    LiveData<List<Long>> getQuoteColls(long id);

    @Query("select count(coll_id) from quote_to_coll where quote_id = :qid")
    int getNumOfCollQuotes(long qid);

    @Query("select count(quote_id) from quote_to_coll where quote_id = :qid")
    int getNumOfQuotes(long qid);

    @Insert
    void insert(QuoteToCollection qtc);

    @Query("delete from quote_to_coll where quote_id = :quoteId")
    void delete(long quoteId);

}
