package com.example.wisewords.model;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.example.wisewords.core.search.SearchItem;
import com.example.wisewords.dao.Repo;

import java.util.List;
import java.util.concurrent.ExecutionException;

public class SearchViewModel extends AndroidViewModel {

    private Repo repo;


    public SearchViewModel(@NonNull Application application) {
        super(application);

        repo = Repo.getInstance(application);
    }

    public List<SearchItem> search(String request) throws ExecutionException, InterruptedException {

        return repo.search(request);

    }
}
