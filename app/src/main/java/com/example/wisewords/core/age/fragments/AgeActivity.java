package com.example.wisewords.core.age.fragments;

import static com.example.wisewords.util.Func.goToPage;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.wisewords.MainActivity;
import com.example.wisewords.R;
import com.example.wisewords.core.mycollection.CollectionListActivity;
import com.example.wisewords.core.search.SearchActivity;
import com.example.wisewords.core.settings.SettingsActivity;
import com.example.wisewords.entity.Age;
import com.example.wisewords.model.AgeViewModel;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class AgeActivity extends AppCompatActivity {

    ImageView itemImg;
    TabLayout aTabs;
    ViewPager2 pager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_age);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        AgeViewModel model = new AgeViewModel(this.getApplication());
        itemImg = findViewById(R.id.age_img);
        ImageButton navBtnCollections = findViewById(R.id.nav_btn_collections);
        ImageButton navBtnHome = findViewById(R.id.nav_btn_home);
        ImageButton navBtnSearch = findViewById(R.id.nav_btn_search);
        ImageButton navBtnSettings = findViewById(R.id.nav_btn_settings);

        navBtnCollections.setOnClickListener(view -> goToPage(getApplicationContext(), CollectionListActivity.class));
        navBtnSettings.setOnClickListener(view -> goToPage(getApplicationContext(), SettingsActivity.class));
        navBtnHome.setOnClickListener(view -> goToPage(getApplicationContext(), MainActivity.class));
        navBtnSearch.setOnClickListener(view -> goToPage(getApplicationContext(), SearchActivity.class));

        TextView tvAgeName = findViewById(R.id.age_tv_name);
        aTabs = findViewById(R.id.age_tabs);
        pager = findViewById(R.id.age_pager);
        Intent intent = getIntent();
        long ageId = intent.getLongExtra("id", 0);
        int img = intent.getIntExtra("img", 0);
        try {
            @SuppressLint("UseCompatLoadingForDrawables") Drawable drawable = this.getDrawable(img);
            itemImg.setImageDrawable(drawable);

        } catch (NullPointerException e) {
            e.getCause();
        }
        Age age = model.getAge(ageId);
        tvAgeName.setText(age.getName());
        FragmentStateAdapter adapter = new AgePagerAdapter(this, age);
        pager.setAdapter(adapter);

        TabLayoutMediator tabLayoutMediator= new TabLayoutMediator(aTabs, pager, new TabLayoutMediator.TabConfigurationStrategy(){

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
                switch(position){
                    case 0:
                        tab.setText("Описание");
                    break;
                    case 1:
                        tab.setText("Авторы");
                    break;
                    case 2:
                        tab.setText("Цитаты");
                    break;
                }
                aTabs.animate();
            }


        });
        tabLayoutMediator.attach();
    }


}