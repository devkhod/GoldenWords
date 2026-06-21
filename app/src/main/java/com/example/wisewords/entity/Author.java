package com.example.wisewords.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.example.wisewords.core.search.SearchItem;

@Entity(tableName = "authors")
public class Author implements SearchItem {
    @PrimaryKey(autoGenerate = true)
    private long id;
    @ColumnInfo(name="name_short")
    private String nameShort;
    @ColumnInfo (name="name_full")
    private  String nameFull;
    private String image;
    private String years;
    private String bio;
    private long countryId;
    private  long ageId;

    public Author() {
    }



    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNameShort() {
        return nameShort;
    }

    public void setNameShort(String nameShort) {
        this.nameShort = nameShort;
    }

    public String getNameFull() {
        return nameFull;
    }

    public void setNameFull(String nameFull) {
        this.nameFull = nameFull;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getYears() {
        return years;
    }

    public void setYears(String years) {
        this.years = years;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public long getCountryId() {
        return countryId;
    }

    public void setCountryId(long countryId) {
        this.countryId = countryId;
    }

    public long getAgeId() {
        return ageId;
    }

    public void setAgeId(long ageId) {
        this.ageId = ageId;
    }


    @Override
    public int getType() {
        return 2;
    }
}
