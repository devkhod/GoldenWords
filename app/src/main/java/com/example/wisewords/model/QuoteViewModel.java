package com.example.wisewords.model;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.wisewords.dao.Repo;
import com.example.wisewords.entity.MyCollection;
import com.example.wisewords.entity.Quote;

import java.util.List;
import java.util.concurrent.ExecutionException;

public class QuoteViewModel extends AndroidViewModel {

    private final Repo repo;
    private final List<Quote> allQuotes;
    private final LiveData<Quote> rQuote;
    //private LiveData<Quote> quote;
    private LiveData<Quote> aQuote;
    private List<Quote> randomQuotes;
    //private final LiveData<List<Quote>> favoriteQuotes;

    public QuoteViewModel(@NonNull Application application) throws ExecutionException, InterruptedException {
        super(application);
        repo = Repo.getInstance(application);
        rQuote = repo.getRandQuote();

        allQuotes = repo.getQuotes();
        randomQuotes = repo.getRandQuotes();

    }

    public LiveData<Quote> getQuote(long id){
        return repo.getQuote(id);

    }

    public LiveData<Quote> getRandQuote(){
        return rQuote;
    }
    public List<Quote> getRandQuotes(){
        return randomQuotes;
    }
    public LiveData<List<Quote>> getAgeQuotes(long aId){return repo.getAgeQuotes(aId);}

    public LiveData<Quote> getAuthQuote(long id){
        aQuote = repo.getAuthQuote(id);
        return aQuote;
    }

    public long addCollection(MyCollection collection) throws ExecutionException, InterruptedException {
        return repo.addCollection(collection);
    }
    public LiveData<List<Quote>> getCollectionQuotes(long id) throws ExecutionException, InterruptedException {
        return repo.getCollQuotes(id);
    }
    public int getCollectionQuotesNumber(long id) throws ExecutionException, InterruptedException {
        return repo.getNumOfCollQuotes(id);
    }


}
