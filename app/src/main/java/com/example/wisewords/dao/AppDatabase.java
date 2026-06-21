package com.example.wisewords.dao;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.wisewords.entity.Age;
import com.example.wisewords.entity.Author;
import com.example.wisewords.entity.Country;
import com.example.wisewords.entity.MyCollection;
import com.example.wisewords.entity.Quote;
import com.example.wisewords.entity.QuoteToCollection;
import com.example.wisewords.entity.User;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Age.class, Country.class, Author.class, Quote.class, MyCollection.class, QuoteToCollection.class, User.class},
        exportSchema =
                false,
        version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract AgeDao ageDao();
    public abstract CountryDao countryDao();
    public abstract AuthorDao authorDao();
    public abstract UserDao userDao();
    public abstract QuoteDao quoteDao();
    public abstract MyCollectionsDao collectionsDao();
    public abstract QuoteToCollDao quoteToCollDao();

    private static AppDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService executor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static AppDatabase getDb(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {

                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "database")
                            .build();

            }
        }
        return INSTANCE;
    }

}