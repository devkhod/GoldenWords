package com.example.wisewords.core.author;

import static com.example.wisewords.util.Func.goToPage;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.wisewords.MainActivity;
import com.example.wisewords.R;
import com.example.wisewords.core.mycollection.CollectionListActivity;
import com.example.wisewords.core.search.SearchActivity;
import com.example.wisewords.core.settings.SettingsActivity;
import com.example.wisewords.entity.Author;
import com.example.wisewords.model.AuthorViewModel;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.io.IOException;
import java.io.InputStream;

public class AuthorActivity extends AppCompatActivity {
    AuthorViewModel authorModel;
    Context context;
    String authorName;
    TextView tvName, tvDet;
    ImageView image;
   // Author currAuthor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_author);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvName = findViewById(R.id.author_page_name);
        tvDet = findViewById(R.id.author_page_years);
        image = findViewById(R.id.author_page_img);

        ImageButton navBtnCollections = findViewById(R.id.nav_btn_collections);
        ImageButton navBtnHome = findViewById(R.id.nav_btn_home);
        ImageButton navBtnSearch = findViewById(R.id.nav_btn_search);
        ImageButton navBtnSettings = findViewById(R.id.nav_btn_settings);

        context = getApplicationContext();
        Intent intent = getIntent();
        authorName = intent.getStringExtra("name");
        authorModel = new ViewModelProvider(this).get(AuthorViewModel.class);


        Author currentAuthor = authorModel.findAuthorByName(authorName);
        authorModel.setAuthor_quotes(currentAuthor.getId());
        //MutableLiveData<List<Quote>> authorQuotes = authorModel.getAuthorQuotes(currentAuthor.getId());

        TabLayout tabs = findViewById(R.id.author_tabs);
        ViewPager2 pager = findViewById(R.id.author_pager);
        FragmentStateAdapter adapter = new AuthorPagerAdapter(this,currentAuthor);
        pager.setAdapter(adapter);


        Log.d("LOGY", "----- AuthorActivity ----->> author image = " + currentAuthor.getImage());
        try(InputStream inputStream = context.getAssets().open(currentAuthor.getImage() + ".jpg")){
            Drawable drawable = Drawable.createFromStream(inputStream, null);
            image.setImageDrawable(drawable);

        }
        catch (IOException e){
            e.getCause();
        }
        tvName.setText(currentAuthor.getNameShort());
        tvDet.setText(currentAuthor.getYears());

        TabLayoutMediator tabLayoutMediator= new TabLayoutMediator(tabs, pager, new TabLayoutMediator.TabConfigurationStrategy(){

            /**
             * Called to configure the tab for the page at the specified position. Typically calls {@link
             * TabLayout.Tab#setText(CharSequence)}, but any form of styling can be applied.
             *
             * @param tab      The Tab which should be configured to represent the title of the item at the given
             *                 position in the data set.
             * @param position The position of the item within the adapter's data set.
             */
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                if(position==0){
                    tab.setText(R.string.bio);
                }
                else{
                    tab.setText(R.string.text_quotes);
                }
                tabs.animate();
            }


        });
        tabLayoutMediator.attach();





        navBtnHome.setOnClickListener(view -> goToPage(getApplicationContext(), MainActivity.class));
        navBtnSettings.setOnClickListener(view -> goToPage(getApplicationContext(), SettingsActivity.class));
        navBtnCollections.setOnClickListener(view -> goToPage(AuthorActivity.this, CollectionListActivity.class));
        navBtnSearch.setOnClickListener(view -> goToPage(getApplicationContext(), SearchActivity.class));
    }
}