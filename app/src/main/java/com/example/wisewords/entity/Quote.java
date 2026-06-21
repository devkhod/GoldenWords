package com.example.wisewords.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.example.wisewords.R;
import com.example.wisewords.core.search.SearchItem;

@Entity(tableName = "quotes")
public class Quote implements SearchItem {
    @PrimaryKey(autoGenerate = true)
    private long id;
    private String text;
    private long author_id;
    private long age_id;
    private long inCollection;
    private long in_favorites;
    private int collImg;



    public Quote() {

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public long getAuthor_id() {
        return author_id;
    }

    public void setAuthor_id(long author_id) {
        this.author_id = author_id;
    }

    public long getIn_favorites() {
        return in_favorites;
    }

    public void setIn_favorites(long in_favorites) {
        this.in_favorites = in_favorites;
    }

    public long getAge_id() {
        return age_id;
    }

    public void setAge_id(long age_id) {
        this.age_id = age_id;
    }

    public long getInCollection() {
        return inCollection;
    }

    public void setInCollection(long inCollection) {

        this.inCollection = inCollection;
    }

    public int getCollImg() {
        if(inCollection > 0){
            collImg = R.drawable.bookmark_grey_filled;
        }else {
            collImg  = R.drawable.bookmark_border_grey;
        }
        return collImg;
    }

    public void setCollImg(int collImg) {
        this.collImg = collImg;
    }


    @Override
    public int getType() {
        return 4;
    }
}
