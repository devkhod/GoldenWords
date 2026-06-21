package com.example.wisewords.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "my_collections")
public class MyCollection {
    @PrimaryKey(autoGenerate = true)
    private long id;
    private int numOfQuotes;
    private String name;

    public MyCollection() {
    }

    public MyCollection(String name) {
        this.name = name;
        this.numOfQuotes = 0;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }

    public int getNumOfQuotes() {
        return numOfQuotes;
    }

    public void setNumOfQuotes(int numOfQuotes) {
        this.numOfQuotes = numOfQuotes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
