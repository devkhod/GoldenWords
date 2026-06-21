package com.example.wisewords.dao;

import android.app.Application;

import com.example.wisewords.R;
import com.example.wisewords.entity.Age;
import com.example.wisewords.entity.Author;
import com.example.wisewords.entity.Country;
import com.example.wisewords.entity.Quote;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DataInstaller {

    private AuthorDao authorDao;
    private QuoteDao quoteDao;
    private Application application;
    private InstallRepo repo;
    private long authorId;
    private long currAge;


    public DataInstaller(Application app) {
       this.application = app;
        repo = new InstallRepo(application);
    }

    public void installData(Application app){

            try {
                fillDb(app);
            } catch (XmlPullParserException e) {
                throw new RuntimeException(e);
            }


    }

    public boolean dbEmpty(){
        if(repo.dbIsEmpty()) {
            return true;
        }
        return false;
    }

    private void fillDb(Application app) throws XmlPullParserException {
        XmlPullParser parser;
        application = app;

        parser = application.getResources().getXml(R.xml.ages);
        while (parser.getEventType()!= XmlPullParser.END_DOCUMENT) {
            if (parser.getEventType() == XmlPullParser.START_TAG && parser.getName().equals("age")) {
                Age age = new Age();
                long ageId = Integer.parseInt(parser.getAttributeValue(null, "id"));
                age.setId(ageId);
                age.setName(parser.getAttributeValue(null, "name"));
                age.setYears(parser.getAttributeValue(null, "years"));
                age.setDescription(parser.getAttributeValue(null, "descr"));
                Age checkedAge = null;
                try {
                    checkedAge = repo.getAge(age.getId());
                    if (checkedAge == null || !checkedAge.equals(age)) {
                        repo.insertAge(age);
                    }
                } catch (ExecutionException | InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
            try {
                parser.next();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        parser = application.getResources().getXml(R.xml.countries);
        while (parser.getEventType()!= XmlPullParser.END_DOCUMENT) {
            if (parser.getEventType() == XmlPullParser.START_TAG && parser.getName().equals("country")) {
                Country country = new Country();
                long countryId = Integer.parseInt(parser.getAttributeValue(null,"id"));
                country.setId(countryId);
                country.setName(parser.getAttributeValue(null,"name"));
                country.setDescription(parser.getAttributeValue(null,"descr"));
                country.setImg(parser.getAttributeValue(null,"img"));
                Country checkedCountry = null;
                try {
                    checkedCountry = repo.getCountry(country.getId());
                    if (checkedCountry == null || !checkedCountry.equals(country)) {
                        repo.insertCountry(country);
                    }
                } catch (ExecutionException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            try {
                parser.next();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        parser = application.getResources().getXml(R.xml.data);

        while (parser.getEventType()!= XmlPullParser.END_DOCUMENT) {
            if (parser.getEventType() == XmlPullParser.START_TAG && parser.getName().equals("author")) {

                String shortName = parser.getAttributeValue(null,"name_short");
                String fullName = parser.getAttributeValue(null,"name_full");
                String years = parser.getAttributeValue(null,"years");
                String image = parser.getAttributeValue(null,"img");
                String bio = parser.getAttributeValue(null,"bio");
                long countryId = Integer.parseInt(parser.getAttributeValue(null,"country_id"));
                long ageId = Integer.parseInt(parser.getAttributeValue(null,"age_id"));
                Author author = new Author();
                author.setNameShort(shortName);
                author.setNameFull(fullName);
                author.setYears(years);
                author.setImage(image);
                author.setBio(bio);
                author.setCountryId(countryId);
                author.setAgeId(ageId);
                Author authorAuthor = null;
                currAge = ageId;
                try {
                    authorAuthor = repo.checkAuthor(author.getNameShort());
                } catch (ExecutionException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
                if (authorAuthor == null || !authorAuthor.equals(author)) {
                    try {
                        authorId = repo.insertAuthor(author);
                    } catch (ExecutionException | InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                try {
                    parser.next();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            if (parser.getEventType() == XmlPullParser.START_TAG && parser.getName().equals("quot")) {
                Quote quote = new Quote();
                quote.setText(parser.getAttributeValue(null,"text"));
                quote.setAuthor_id(authorId);
                quote.setAge_id(currAge);

                Quote checkPhrase = null;
                try {
                    checkPhrase = repo.getQuote(quote.getId());
                } catch (ExecutionException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
                if(checkPhrase == null || !checkPhrase.equals(quote)) {
                    try {
                        repo.insertQuote(quote);
                    } catch (ExecutionException | InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                try {
                    parser.next();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }

            try {
                parser.next();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
