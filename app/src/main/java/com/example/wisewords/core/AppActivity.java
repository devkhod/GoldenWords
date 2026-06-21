package com.example.wisewords.core;

import android.content.Context;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wisewords.R;
import com.example.wisewords.core.author.AuthorsRVAdapter;
import com.example.wisewords.core.quote.QuoteRVAdapter;
import com.example.wisewords.entity.Quote;
import com.example.wisewords.model.AuthorViewModel;
import com.example.wisewords.model.QuoteViewModel;

import java.util.List;

public class AppActivity extends AppCompatActivity {
    AuthorViewModel authorModel;
    QuoteViewModel quoteModel;
    Context context;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_app);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        context = getApplicationContext();
        RecyclerView recyclerView = findViewById(R.id.quote_list);
        AuthorsRVAdapter adapter = new AuthorsRVAdapter(new AuthorsRVAdapter.AuthorDiff(), context);
        QuoteRVAdapter q_adapter = new QuoteRVAdapter(new QuoteRVAdapter.QuoteDiff(), context);
        recyclerView.setAdapter(q_adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        quoteModel = new ViewModelProvider(this).get(QuoteViewModel.class);
        List<Quote> quoteList = quoteModel.getRandQuotes();
        q_adapter.submitList(quoteList);
//        quoteModel.getRandQuotes().observe(this, quotes ->{
//            q_adapter.submitList(quotes);
//        });
        authorModel = new ViewModelProvider(this).get(AuthorViewModel.class);
        authorModel.getAuthors().observe(this, authors -> {
            adapter.submitList(authors);
        });

    }
    
}