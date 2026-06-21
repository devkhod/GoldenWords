package com.example.wisewords.model;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.wisewords.dao.Repo;
import com.example.wisewords.entity.Author;
import com.example.wisewords.entity.Quote;

import java.util.List;

public class AuthorViewModel extends AndroidViewModel {

    private Repo repo;
    private final LiveData<List<Author>> authors;
    private LiveData<List<Author>> countryAuthors;
    private Author author;
    private LiveData<List<Quote>> author_quotes;

    public AuthorViewModel(@NonNull Application application) {
        super(application);
        repo = Repo.getInstance(application);
        authors = repo.getAuthors();
    }


    public Author getAuthor(long id){
        author = repo.getAuthor(id);
        return author;
    }
    public LiveData<List<Author>> getAuthors(){
        return authors;
    }
    public LiveData<List<Author>> getAuthorsByCountry(long country_id){
        return repo.getAuthorsByCountry(country_id);
    }
    public LiveData<List<Author>> getAuthorsByAge(long age_id){
        return repo.getAuthorsByAge(age_id);
    }
    public Author findAuthorByName(String name){
        return repo.getAuthorByName(name);
    }
    public LiveData<List<Author>> searchAuthors(String query){
        return repo.getAuthors(query);
    }
    public LiveData<List<Quote>>getAuthorQuotes(long author_id){

        author_quotes = repo.getAuthorQuotes(author_id);

        return author_quotes;
    }

    public void setAuthor_quotes(long id) {

        this.author_quotes=getAuthorQuotes(id);
    }
}
