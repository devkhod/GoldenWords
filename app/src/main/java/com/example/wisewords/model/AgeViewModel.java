package com.example.wisewords.model;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.wisewords.dao.Repo;
import com.example.wisewords.entity.Age;

import java.util.List;

public class AgeViewModel extends AndroidViewModel {

    private Repo repo;
    private final LiveData<List<Age>> ages;
    private Age age;


    public AgeViewModel(@NonNull Application application) {
        super(application);
        repo = Repo.getInstance(application);
        ages = repo.getAges();

    }
    public LiveData<List<Age>> getAllAges(){ return ages; }
    public Age getAge(long id){
        if(this.age == null) {
            this.age = repo.getAge(id);
        }
        return this.age;
    }
}
