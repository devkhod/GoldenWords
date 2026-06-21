package com.example.wisewords.core.mycollection;

import static com.example.wisewords.util.Func.goToPage;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.wisewords.MainActivity;
import com.example.wisewords.R;
import com.example.wisewords.core.settings.SettingsActivity;
import com.example.wisewords.entity.MyCollection;
import com.example.wisewords.model.CollectionViewModel;
import com.example.wisewords.model.QuoteViewModel;

import java.util.List;
import java.util.concurrent.ExecutionException;

public class CollectionListActivity extends AppCompatActivity {
    ImageButton navBtnSettings, navBtnCollections, navBtnHome, navtnSearch;
    LinearLayout listContainer;
    CollectionViewModel cModel;
    QuoteViewModel qModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_collection_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        cModel = new ViewModelProvider(this).get(CollectionViewModel.class);
        qModel = new ViewModelProvider(this).get(QuoteViewModel.class);
        navBtnCollections=findViewById(R.id.nav_btn_collections);
        navBtnHome = findViewById(R.id.nav_btn_home);
        navtnSearch =findViewById(R.id.nav_btn_search);
        navBtnSettings = findViewById(R.id.nav_btn_settings);
        listContainer = findViewById(R.id.coll_list_container);

        navBtnCollections.setEnabled(false);
        navBtnCollections.setEnabled(false);
        navBtnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToPage(getApplicationContext(),MainActivity.class);

            }
        });
        navBtnSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToPage(getApplicationContext(),SettingsActivity.class);
                navBtnCollections.setEnabled(true);
                navBtnCollections.setImageResource(R.drawable.bookmarks_bordered_grey);
            }
        });
        navtnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_SEARCH);
                startActivity(intent);
                //openSearch();
            }
        });
        LayoutInflater inflater = getLayoutInflater();

        try {
            cModel.getCollections().observe(this, new Observer<List<MyCollection>>() {
                @Override
                public void onChanged(List<MyCollection> myCollections) {
                   // String numOfQuotes = String.valueOf(myCollections.size());
                    for(MyCollection mc : myCollections){
                        final long mcId = mc.getId();


                        View view = inflater.inflate(R.layout.collection_item, listContainer,false);
                        TextView tvName = view.findViewById(R.id.tv_coll_name);
                        TextView tvNum = view.findViewById(R.id.tv_quots_in_coll);
                        tvName.setText(mc.getName());


                        try {
                            qModel.getCollectionQuotes(mcId).observe(CollectionListActivity.this, quotes -> {
                                tvNum.setText(String.valueOf(quotes.size()));
                                System.out.println(">>> CollectionListActivity -> numOfQuotes " + quotes.size()  );
                            });
                        } catch (ExecutionException e) {
                            throw new RuntimeException(e);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }



                        view.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                Intent intent = new Intent(CollectionListActivity.this, CollectionDetailsActivity.class);
                                intent.putExtra("id", mcId);
                                intent.putExtra("name", mc.getName());
                                startActivity(intent);
                            }
                        });
                        view.setOnLongClickListener(new View.OnLongClickListener() {
                            @Override
                            public boolean onLongClick(View view) {
                                AlertDialog diaBox = AskOption(mc);
                                diaBox.show();

                                return false;
                            }
                        });
                        listContainer.addView(view);
                    }
                }
            });
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }
    int getNumOfQuotes(long id) throws ExecutionException, InterruptedException {
        return cModel.getNumOfQuotes(id);
    }
    AlertDialog AskOption(MyCollection c)
    {
        AlertDialog myQuittingDialogBox = new AlertDialog.Builder(this)
                // set message, title, and icon
                .setTitle("Удаление")
                .setMessage("Удалить эту коллекцию?")
                .setIcon(android.R.drawable.ic_delete)
                .setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        dialog.dismiss();

                    }
                })
                .setPositiveButton("Удалить", new DialogInterface.OnClickListener() {

                    public void onClick(DialogInterface dialog, int whichButton) {
                        try {
                            if(c.getNumOfQuotes() > 0) {
                                return;
                            }  else {
                                cModel.deleteColl(c);
                            }
                        } catch (ExecutionException e) {
                            throw new RuntimeException(e);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }

                        dialog.dismiss();
                    }

                })

                .create();

        return myQuittingDialogBox;
    }
}