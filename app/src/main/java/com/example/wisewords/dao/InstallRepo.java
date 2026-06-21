package com.example.wisewords.dao;

import android.app.Application;

import com.example.wisewords.entity.Age;
import com.example.wisewords.entity.Author;
import com.example.wisewords.entity.Country;
import com.example.wisewords.entity.Quote;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class InstallRepo {

    AgeDao ageDao;
    CountryDao countryDao;
    AuthorDao authorDao;
    QuoteDao quoteDao;
    AppDatabase db;

    Age checkedAge;
    Country checkedCountry;
    Author author;
    Quote checkedQuote;
    List<Quote> quotes;
    boolean dbEmpty;


    public InstallRepo(Application application){
        db = AppDatabase.getDb(application);
        ageDao = db.ageDao();
        countryDao = db.countryDao();
        authorDao = db.authorDao();
        quoteDao = db.quoteDao();
        dbEmpty = dbIsEmpty();

    }

    Age getAge(long age_id)throws ExecutionException, InterruptedException {
        Future<Age> f = AppDatabase.executor.submit(new Callable<Age>() {
            @Override
            public Age call() {
                return ageDao.getAge(age_id);
            }
        });
        checkedAge = f.get();
        return checkedAge;
    }

    void insertAge(Age _age)  throws ExecutionException, InterruptedException{
        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                ageDao.delete(_age);
                //Log.d(LOG_TAG,"!!!!!   Repo ====> insertAge - > : " + _age.name);
                ageDao.insert(_age);
                return true;
            }
        });
        future.get();

    }

    Country getCountry(long country_id)throws ExecutionException, InterruptedException {
        Future<Country> f = AppDatabase.executor.submit(new Callable<Country>() {
            @Override
            public Country call() {
                return countryDao.getCountry(country_id);
            }
        });
        checkedCountry = f.get();
        return checkedCountry;
    }

    void insertCountry(Country c) throws ExecutionException, InterruptedException {
        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                countryDao.delete(c);
                countryDao.insertCountry(c);
                return true;
            }
        });
        future.get();
    }

    Author checkAuthor(String name) throws ExecutionException, InterruptedException {
        Future<Author> f = AppDatabase.executor.submit(new Callable<Author>() {
            @Override
            public Author call() {
                return authorDao.getByName(name);
            }
        });
        author = f.get();

        return author;
    }

    long insertAuthor(Author a) throws ExecutionException, InterruptedException {
        Future<Long> future = AppDatabase.executor.submit(new Callable<Long>() {
            @Override
            public Long call() throws Exception {
                authorDao.delete(a);
                return authorDao.insertAuthor(a);
            }
        });
        long auth_id = future.get();
        return auth_id;
    }

    boolean dbIsEmpty() {
        boolean empty =false;
        Future<List<Quote>> f = AppDatabase.executor.submit(new Callable<List<Quote>>() {
            @Override
            public List<Quote> call() {
                return quoteDao.getAllQuotes();
            }
        });
        try {
            if(f.get().isEmpty()) {
                empty = true;
            }

        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        return empty;
    }

    List<Quote> getAllQuotes() throws ExecutionException, InterruptedException {

        Future<List<Quote>> f = AppDatabase.executor.submit(new Callable<List<Quote>>() {
            @Override
            public List<Quote> call() {
                return quoteDao.getAllQuotes();
            }
        });
        quotes = f.get();

        return quotes;
    }

    Quote getQuote(long quote_id) throws ExecutionException, InterruptedException {

        Future<Quote> f = AppDatabase.executor.submit(new Callable<Quote>() {
            @Override
            public Quote call() {
                return quoteDao.checkQuote(quote_id);
            }
        });
        checkedQuote = f.get();

        return checkedQuote;
    }

    void insertQuote(Quote q) throws ExecutionException, InterruptedException {
        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                quoteDao.delete(q);
                quoteDao.insert(q);
                return true;
            }
        });
        future.get();
    }

}
