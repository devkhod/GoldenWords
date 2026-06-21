package com.example.wisewords.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.example.wisewords.core.search.SearchItem;

@Entity(tableName = "ages")
public class Age implements SearchItem {

    @PrimaryKey
    private long id;
    private String name;
    private String years;
    private String description;

    public Age() {
    }

    @Override
    public int getType() {
        return 1; // Тип для цитаты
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

    public String getYears() {
        return years;
    }

    public void setYears(String years) {
        this.years = years;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
