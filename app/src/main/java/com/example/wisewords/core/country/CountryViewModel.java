package com.example.wisewords.core.country;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.wisewords.dao.Repo;
import com.example.wisewords.entity.Country;

import java.util.List;

public class CountryViewModel extends AndroidViewModel {

    private final Repo repo;
    private final LiveData<List<Country>> countries;
    public CountryViewModel(@NonNull Application application) {
        super(application);
        repo = Repo.getInstance(application);
        countries = repo.getCountries();
    }

    public LiveData<List<Country>> getCountries(){ return countries; }

    public Country getCountry(long id){
        return repo.getCountry(id);
    }
}