package com.example.wisewords.core.search;

import android.os.Bundle;
import android.widget.SearchView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wisewords.R;
import com.example.wisewords.model.SearchViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class SearchActivity extends AppCompatActivity {
    //private ImageButton appSearchBtn, clearBtn;
    private RecyclerView searchRV;
    private SearchViewModel searchModel;
    private SearchRVAdapter adapter;
    List<SearchItem> items;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        items = new ArrayList<>();
        SearchView searchRequest = findViewById(R.id.request_text);
        searchRV = findViewById(R.id.search_rv);
        searchRequest.setFocusable(true);
        searchRequest.setIconified(false); // Раскрываем SearchView (если используется в compact mode)
        searchRequest.requestFocus();


        searchRV.setLayoutManager(new LinearLayoutManager(this));
        searchModel = new ViewModelProvider(this).get(SearchViewModel.class);
        searchRequest.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                try {
                    items = searchModel.search(newText);
                    if(newText.isEmpty()){
                        items.clear();
                    }
                } catch (ExecutionException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
                adapter = new SearchRVAdapter(items, getApplicationContext(),newText);
               // adapter.filter(newText); // Фильтруем адаптер по введенному тексту
                searchRV.setAdapter(adapter);

                return true;
            }
        });



    }
//    private TextWatcher createTextWatcher() {
//        return new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence charSequence, int start, int before, int count) {
////                if(charSequence.length() < 3){
////                    return;
////                }
//
//            }
//
//            @Override
//            public void afterTextChanged(Editable editable) {
//
//            }
//        };
//    }

}