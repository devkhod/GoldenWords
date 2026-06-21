package com.example.wisewords.dao;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.wisewords.core.search.SearchItem;
import com.example.wisewords.entity.Age;
import com.example.wisewords.entity.Author;
import com.example.wisewords.entity.Country;
import com.example.wisewords.entity.MyCollection;
import com.example.wisewords.entity.Quote;
import com.example.wisewords.entity.QuoteToCollection;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public final class Repo {

    private static Repo INSTANCE;

    private final AgeDao ageDao;
    private final CountryDao countryDao;
    private final AuthorDao authorDao;
    private final QuoteDao quoteDao;
    private final MyCollectionsDao mcDao;
    private final QuoteToCollDao qtcDao;
    private UserDao userDao;
    private AppDatabase db;

    private Age age;
    private LiveData<List<Age>> ages;

    private Country country;
    private LiveData<List<Country>> countries;

    private Author author;
    private LiveData<List<Author>> authors;

    private Quote quote;
    private LiveData<Quote> randQuote;
    private List<Quote> quotes;
    private List<Quote> authorQuotes;
    private LiveData<List<Quote>> ageQuotes;

    private LiveData<MyCollection> collection;
    private LiveData<List<MyCollection>> collections;


    private LiveData<List<Quote>> favorites;




    private Repo(Context context){
        db = AppDatabase.getDb(context);
        ageDao = db.ageDao();
        countryDao = db.countryDao();
        userDao = db.userDao();
        authorDao = db.authorDao();
        quoteDao = db.quoteDao();
        mcDao = db.collectionsDao();
        qtcDao = db.quoteToCollDao();
    }

    public static Repo getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = new Repo(context);
        }
        return INSTANCE;
    }

    //---------------------------    AGE   -----------------------------------------------------------------------
    public Age getAge(long age_id){
        Future<Age> future = AppDatabase.executor.submit(new Callable<Age>() {
            @Override
            public Age call() throws Exception {
                Age a = ageDao.getAgeById(age_id);
                return a;
            }
        });

        try {
            age = future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        return age;
    }

    public LiveData<List<Age>> getAges() {
        return ageDao.getAll();
    }

    
    //---------------------------    AGE   -----------------------------------------------------------------------



    //---------------------------    COUNTRY   -----------------------------------------------------------------------

    public Country getCountry(long country_id){
        Future<Country> future = AppDatabase.executor.submit(new Callable<Country>() {
            @Override
            public Country call() throws Exception {
                Country a = countryDao.getCountry(country_id);
                return a;
            }
        });

        try {
            country = future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        return country;
    }

    public LiveData<List<Country>> getCountries(){
          countries = countryDao.getCountries();


        return countries;
    }
    
    //---------------------------    COUNTRY   -----------------------------------------------------------------------



    //---------------------------    AUTHOR   -----------------------------------------------------------------------


    public Author getAuthor(long author_id){
        Future<Author> future = AppDatabase.executor.submit(new Callable<Author>() {
            @Override
            public Author call() throws Exception {
                Author a = authorDao.getById(author_id);
                return a;
            }
        });

        try {
            author = future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        return author;
    }

    public Author getAuthorByName(String name){
        Future<Author> future = AppDatabase.executor.submit(new Callable<Author>() {
            @Override
            public Author call() throws Exception {
                Author a = authorDao.getByName(name);
                return a;
            }
        });

        try {
            author = future.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        return author;
    }


    public void updateAuthor(Author author) throws ExecutionException, InterruptedException {
        Future<Long> future = AppDatabase.executor.submit(new Callable<Long>() {
            @Override
            public Long call() throws Exception {
                authorDao.update(author);
                return 0l;
            }
        });

        future.get();
    }

    public LiveData<List<Author>> getAuthors(){
        authors = authorDao.getAll();
        return authors;
    }

    public LiveData<List<Author>> getAuthorsByCountry(long id){
        authors = authorDao.getByCountry(id);
        return authors;
    }

    public LiveData<List<Author>> getAuthorsByAge(long id){
        authors = authorDao.getByAge(id);
        return authors;
    }

    public LiveData<List<Author>> getAuthors(String query) {
        authors = authorDao.search(query);
        return authors;
    }


    //---------------------------    AUTHOR   -----------------------------------------------------------------------



    //---------------------------    Quote   -----------------------------------------------------------------------

    public LiveData<Quote> getQuote(long rand_id) {

        return quoteDao.getQuote(rand_id);
    }

    public LiveData<List<Quote>> getAuthorQuotes(long author_id){
        return quoteDao.getByAuthor(author_id);
    }

    public LiveData<List<Quote>> getAgeQuotes(long age_id){

        ageQuotes = quoteDao.getByAge(age_id);

        return ageQuotes;
    }

    public List<Quote> getQuotes() throws ExecutionException, InterruptedException {


        Future<List<Quote>> future = AppDatabase.executor.submit(new Callable<List<Quote>>() {
            @Override
            public List<Quote> call() throws Exception {

                List<Quote> qList = quoteDao.getQuotes();

                return qList;

            }
        });

        return future.get();
    }

    public LiveData<Quote> getRandQuote(){
        randQuote = quoteDao.getRandQuote();
        return randQuote;
    }

    public LiveData<Quote> getAuthQuote(long id){
        randQuote = quoteDao.getQuoteLive(id);
        return randQuote;
    }

    public List<Quote> getRandQuotes() throws ExecutionException, InterruptedException {
        Future<List<Quote>> future = AppDatabase.executor.submit(new Callable<List<Quote>>() {
            @Override
            public List<Quote> call() throws Exception {

                List<Quote> qList = quoteDao.getRandQuotes();

                return qList;

            }
        });

        quotes = future.get();

        return quotes;
    }

    public LiveData<List<Quote>> getCollQuotes(long id) throws ExecutionException, InterruptedException {
        return quoteDao.getCollQuotes(id);
    }





    public void addToColl(long collId, long quote_id) throws ExecutionException, InterruptedException {
        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {;
                QuoteToCollection qtc = new QuoteToCollection();
                qtc.addToCollection(collId,quote_id);
                qtcDao.insert(qtc);
                quoteDao.updateInColl(collId, quote_id);
                return true;
            }
        });
        future.get();

    }

    public void updateNumOfQuotes(long collId, char ch) throws ExecutionException, InterruptedException {
        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                MyCollection mc = mcDao.getById(collId);
                int num = mc.getNumOfQuotes() + ch + 1;
                mcDao.updateNumOfQuotes(collId,num);
                return true;
            }
        });
        future.get();

    }
    public void minusNumOfQuotes(long collId, char ch) throws ExecutionException, InterruptedException {
        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                MyCollection mc = mcDao.getById(collId);
                int num = mc.getNumOfQuotes() - 1;
                mcDao.updateNumOfQuotes(collId,num);
                return true;
            }
        });
        future.get();

    }

    public void removeColl(MyCollection mc) throws ExecutionException, InterruptedException {
        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                mcDao.delete(mc);
                return true;
            }
        });
        future.get();

    }



    //---------------------------    Quote   -----------------------------------------------------------------------



    //---------------------------    COLLECTIONS   ---------------------------------------------------------------
    public LiveData<List<MyCollection>> getCollections() throws ExecutionException, InterruptedException {
        return mcDao.getAll();
    }
    public MyCollection getCollectionByName(String name) throws ExecutionException, InterruptedException {

        Future<MyCollection> future = AppDatabase.executor.submit(new Callable<MyCollection>() {
            @Override
            public MyCollection call() throws Exception {

                return mcDao.getByName(name);

            }
        });
        return future.get();
    }

    public long addCollection(MyCollection mc) throws ExecutionException, InterruptedException {
        Future<Long> future = AppDatabase.executor.submit(new Callable<Long>() {
            @Override
            public Long call() throws Exception {

                    return mcDao.insert(mc);

            }
        });
       return future.get();
    }

    public int getNumOfCollQuotes(long id) throws ExecutionException, InterruptedException {
        Future<Integer> future = AppDatabase.executor.submit(new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {

                return qtcDao.getNumOfCollQuotes(id);

            }
        });
        int num = future.get();
        if(num == -1){
            num=0;
        }
        return num;
    }

    public boolean checkForColl(long qid) throws ExecutionException, InterruptedException {
        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                int q = qtcDao.getNumOfCollQuotes(qid);
                return q > 0;

            }
        });

        return future.get();
    }

    public List<Quote> getCollectionQuotes(long coll_id) throws ExecutionException, InterruptedException {
        Future<List<Quote>> future = AppDatabase.executor.submit(new Callable<List<Quote>>() {
            @Override
            public List<Quote> call() throws Exception {

                List<Quote> qList = new ArrayList<>();
                List<Long> list = qtcDao.getQuoteIds(coll_id);
                if(list !=null) {
                    for (long id : list){
                        Quote q = quoteDao.getQuote(id).getValue();
                        qList.add(q);
                    }

                }
                return qList;

            }
        });

        return future.get();
    }

    public List<String> getCollNames() throws ExecutionException, InterruptedException {
        Future<List<String>> future = AppDatabase.executor.submit(new Callable<List<String>>() {
            @Override
            public List<String> call() throws Exception {

                return mcDao.getNames();

            }
        });

        return future.get();
    }
    public List<MyCollection> getColls() throws ExecutionException, InterruptedException {
        Future<List<MyCollection>> future = AppDatabase.executor.submit(new Callable<List<MyCollection>>() {
            @Override
            public List<MyCollection> call() throws Exception {

                return mcDao.getColls();

            }
        });

        return future.get();
    }

    public void removeFromCollection(long quoteId) throws ExecutionException, InterruptedException {
        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                qtcDao.delete(quoteId);
                quoteDao.updateInColl(0, quoteId);
                return true;
            }
        });
        future.get();

    }

    //================================================   SEARCH   =======================================================

    public List<SearchItem> search(String request) throws ExecutionException, InterruptedException {
        List<SearchItem> result = new ArrayList<>();
        Future<List<SearchItem>> future = AppDatabase.executor.submit(new Callable<List<SearchItem>>() {
            @Override
            public List<SearchItem> call() throws Exception {
                List<Quote> ql = quoteDao.searchQuotes(request);
                List<Author> al = authorDao.searchAuthor(request);

                if(!al.isEmpty()){
                    result.addAll(al);
                    //result.addAll(al);
                }
                if(!ql.isEmpty()){
                    result.addAll(ql);
                    //result.addAll(ql);
                }

                return result;

            }
        });

        return future.get();


    }


//    void QuoteToCollection(QuoteToFav ptf) throws ExecutionException,
//            InterruptedException {
//        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
//            @Override
//            public Boolean call() throws Exception {
//                pTFDao.insert(ptf);
//                return true;
//            }
//        });
//        future.get();
//
//
//
//    public boolean checkFavs() throws ExecutionException, InterruptedException {
//
//        Future<Boolean> future = AppDatabase.executor.submit(new Callable<Boolean>() {
//            @Override
//            public Boolean call() throws Exception {
//                return mcDao.isEmpty();
//            }
//        });
//        return future.get();
//    }
//
//    public int deleteFromFav(long QuoteId) throws ExecutionException, InterruptedException {
//        Future<Integer> future = AppDatabase.executor.submit(new Callable<Integer>() {
//            @Override
//            public Integer call() throws Exception {
//                return pTFDao.deleteFromFavs(QuoteId);
//            }
//        });
//        return future.get();
//    }
//
//    public int deleteFromCollection(long QuoteId) throws ExecutionException, InterruptedException {
//        Future<Integer> future = AppDatabase.executor.submit(new Callable<Integer>() {
//            @Override
//            public Integer call() throws Exception {
//                return pTFDao.deleteFromCollection(QuoteId);
//            }
//        });
//        return future.get();
//    }

    //---------------------------   COLLECTIONS   -----------------------------------------------------------------------


}
