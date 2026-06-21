package com.example.wisewords.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.example.wisewords.core.search.SearchItem;

@Entity(tableName = "countries")
public class Country implements SearchItem {

    @PrimaryKey
    private  long  id;
    private String name;
    private String description;
    private String img;
    private int numOfAuthors;
    private int numOfQuotes;

    public Country() {
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public int getNumOfAuthors() {
        return numOfAuthors;
    }

    public void setNumOfAuthors(int numOfAuthors) {
        this.numOfAuthors = numOfAuthors;
    }

    public int getNumOfQuotes() {
        return numOfQuotes;
    }

    public void setNumOfQuotes(int numOfQuotes) {
        this.numOfQuotes = numOfQuotes;
    }


    @Override
    public int getType() {
        return 3;
    }
}
