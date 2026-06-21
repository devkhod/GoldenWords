package com.example.wisewords.core.country;

import static com.example.wisewords.util.Func.goToPage;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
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
import com.example.wisewords.entity.Country;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.io.IOException;
import java.io.InputStream;

public class CountryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_country);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextView tvName = findViewById(R.id.activity_country_name);
        ImageView itemImg = findViewById(R.id.country_image);
        TabLayout tabs = findViewById(R.id.country_tabs);
        ViewPager2 pager = findViewById(R.id.country_pager);

        ImageButton navBtnCollections = findViewById(R.id.nav_btn_collections);
        ImageButton navBtnHome = findViewById(R.id.nav_btn_home);
        ImageButton navBtnSearch = findViewById(R.id.nav_btn_search);
        ImageButton navBtnSettings = findViewById(R.id.nav_btn_settings);

        Intent intent = getIntent();
        long countryID = intent.getLongExtra("id", 0);
        CountryViewModel cModel = new ViewModelProvider(this).get(CountryViewModel.class);
        Country currentCountry = cModel.getCountry(countryID);
        FragmentStateAdapter adapter = new CountryPagerAdapter(this, currentCountry);
        pager.setAdapter(adapter);
        tvName.setText(currentCountry.getName());
        try(InputStream inputStream = this.getAssets().open(currentCountry.getImg())){
            Drawable drawable = Drawable.createFromStream(inputStream, null);
            itemImg.setImageDrawable(drawable);

        }
        catch (IOException e){
            System.out.println("Не удалось загрузить изображение." + '\n');
            e.getCause();
        }

        TabLayoutMediator tabLayoutMediator= new TabLayoutMediator(tabs, pager, (tab, position) -> {
            if(position==0){
                tab.setText("Описание");
            }
            else{
                tab.setText("Авторы");
            }
            tabs.animate();
        });
        tabLayoutMediator.attach();
        navBtnHome.setOnClickListener(view -> goToPage(getApplicationContext(), MainActivity.class));
        navBtnSettings.setOnClickListener(view -> goToPage(getApplicationContext(), SettingsActivity.class));
        navBtnCollections.setOnClickListener(view -> goToPage(CountryActivity.this, CollectionListActivity.class));
        navBtnSearch.setOnClickListener(view -> goToPage(getApplicationContext(), SearchActivity.class));
    }
}