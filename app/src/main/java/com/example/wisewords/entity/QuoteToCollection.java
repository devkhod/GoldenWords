package com.example.wisewords.entity;

import androidx.room.Entity;

@Entity(primaryKeys = {"coll_id", "quote_id"}, tableName = "quote_to_coll")
public class QuoteToCollection {
    private long coll_id;
    private long quote_id;


    public QuoteToCollection() {
    }

    public void addToCollection(long collId, long quoteId) {
        setColl_id(collId);
        setQuote_id(quoteId);
    }

    public long getQuote_id() {
        return quote_id;
    }

    public void setQuote_id(long quote_id) {
        this.quote_id = quote_id;
    }

    public long getColl_id() {
        return coll_id;
    }

    public void setColl_id(long coll_id) {
        this.coll_id = coll_id;
    }

}
