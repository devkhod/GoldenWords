package com.example.wisewords.core.mycollection;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wisewords.R;
import com.example.wisewords.core.quote.QuoteRVAdapter;
import com.example.wisewords.model.AuthorViewModel;
import com.example.wisewords.model.CollectionViewModel;
import com.example.wisewords.model.QuoteViewModel;

import java.util.concurrent.ExecutionException;

public class CollectionDetailsActivity extends AppCompatActivity {
    AuthorViewModel aModel;
    QuoteViewModel model;
    CollectionViewModel cModel;
    TextView cName;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_collection_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent intent = getIntent();
        cModel = new ViewModelProvider(this).get(CollectionViewModel.class);

        cName = findViewById(R.id.collection_name);
        model = new ViewModelProvider(this).get(QuoteViewModel.class);
        aModel = new ViewModelProvider(this).get(AuthorViewModel.class);
        long collId = intent.getLongExtra("id", 0);
        String collectionName = intent.getStringExtra("name");
        cName.setText(collectionName);
//        model.getCollectionQuotes(collId).observe(this, new Observer<List<Quote>>() {
//            @Override
//            public void onChanged(List<Quote> quotes) {
//
//            }
//        });
        QuoteRVAdapter q_adapter = new QuoteRVAdapter(new QuoteRVAdapter.QuoteDiff(), this);
        RecyclerView quotesRV = findViewById(R.id.rv_coll_quotes);
        quotesRV.setAdapter(q_adapter);
        quotesRV.setLayoutManager(new LinearLayoutManager(this));

        try {
            model.getCollectionQuotes(collId).observe(this,quotes -> {
                q_adapter.submitList(quotes);
            });

            } catch (ExecutionException | InterruptedException ex) {
            throw new RuntimeException(ex);
        }

    }

}