package com.example.wisewords.model;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.wisewords.dao.Repo;
import com.example.wisewords.entity.MyCollection;
import com.example.wisewords.entity.Quote;

import java.util.List;
import java.util.concurrent.ExecutionException;

public class CollectionViewModel extends AndroidViewModel {
    Repo repo;
    LiveData<List<MyCollection>> cList;
    List<String> collNames;
    MyCollection mc;


    public CollectionViewModel(Application application) throws ExecutionException, InterruptedException {
        super(application);
        repo = Repo.getInstance(application);
        collNames = repo.getCollNames();
    }
    public LiveData<List<MyCollection>> getCollections() throws ExecutionException, InterruptedException {
        return repo.getCollections();
    }
    public MyCollection getCollByName(String name) throws ExecutionException, InterruptedException {
        mc = repo.getCollectionByName(name);
        return mc;
    }
    public List<String> getCollNames(){
        return collNames;
    }
    public long addColl(String name) throws ExecutionException, InterruptedException {
        if(!name.isEmpty()){
            MyCollection mc = new MyCollection(name);
            return repo.addCollection(mc);
        }
        return -1;
    }
    public boolean checkForCollection(long q_id) throws ExecutionException, InterruptedException {
        return repo.checkForColl(q_id);
    }
    public void addQuoteToColl(long coll, Quote quote) throws ExecutionException, InterruptedException {
        repo.addToColl(coll, quote.getId());
    }
    public void deleteColl(MyCollection mc) throws ExecutionException, InterruptedException {
        repo.removeColl(mc);
    }
    public void deleteFromColl(Quote quote) throws ExecutionException, InterruptedException {
        repo.removeFromCollection(quote.getId());

    }

    public int getNumOfQuotes(long id) throws ExecutionException, InterruptedException {
        return repo.getNumOfCollQuotes(id);
    }
    public List<MyCollection> getCollectionList() throws ExecutionException, InterruptedException {
        return repo.getColls();
    }
    public List<Quote> getCollectionQuotes(long coll_id) throws ExecutionException, InterruptedException {
        return repo.getCollectionQuotes(coll_id);
    }
}
