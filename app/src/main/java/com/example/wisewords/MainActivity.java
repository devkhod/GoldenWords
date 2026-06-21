package com.example.wisewords;

import static com.example.wisewords.util.Func.goToPage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.preference.PreferenceManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.wisewords.core.mycollection.CollectionListActivity;
import com.example.wisewords.core.search.SearchActivity;
import com.example.wisewords.core.settings.SettingsActivity;
import com.example.wisewords.dao.DataInstaller;
import com.example.wisewords.entity.Quote;
import com.example.wisewords.model.AuthorViewModel;
import com.example.wisewords.model.QuoteViewModel;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity  implements Animation.AnimationListener {
    long authorId;
    boolean rqCollapesed;
    CardView randCard;
    TextView tvRandQuote;
    TextView tvRandAuth;
    ImageView arrow;
    String randomText;
    Animation collapseAnimation;
    Animation expandAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        boolean isDarkMode = sharedPreferences.getBoolean("theme_switch", false);

        // Установить тему
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        DataInstaller dataInstaller = new DataInstaller(getApplication());
        if(dataInstaller.dbEmpty()){
            dataInstaller.installData(getApplication());
        }

        randCard = findViewById(R.id.card_random_quote);
        ImageButton navBtnCollections = findViewById(R.id.nav_btn_collections);
        ImageButton navBtnHome = findViewById(R.id.nav_btn_home);
        ImageButton navBtnSearch = findViewById(R.id.nav_btn_search);
        ImageButton navBtnSettings = findViewById(R.id.nav_btn_settings);



        navBtnHome.setEnabled(false);
        navBtnCollections.setOnClickListener(view -> goToPage(MainActivity.this,CollectionListActivity.class));
        navBtnSettings.setOnClickListener(view -> goToPage(getApplicationContext(), SettingsActivity.class));
        navBtnSearch.setOnClickListener(view -> goToPage(getApplicationContext(), SearchActivity.class));

        randCard.setOnClickListener(view -> collapseCard());


        rqCollapesed = false;
        arrow = findViewById(R.id.btn_collapse);
        arrow.setOnClickListener(view -> collapseCard());
        TabLayout tabs = findViewById(R.id.tabs_main);
        ViewPager2 pager = findViewById(R.id.pager_main);

        tvRandQuote = findViewById(R.id.tv_rand_quote);
        tvRandAuth = findViewById(R.id.tv_rand_auth);
        QuoteViewModel qModel = new ViewModelProvider(this).get(QuoteViewModel.class);
        AuthorViewModel aModel = new ViewModelProvider(this).get(AuthorViewModel.class);
        Observer<Quote> quoteObserver = quote -> {
            randomText = quote.getText();
            tvRandQuote.setText(randomText);
            authorId = quote.getAuthor_id();
            String aName = aModel.getAuthor(authorId).getNameShort();
            tvRandAuth.setText(aName);
        };

        qModel.getRandQuote().observe(this,quoteObserver);
        FragmentStateAdapter adapter = new MainPagerAdapter(this);
        pager.setAdapter(adapter);
        TabLayoutMediator tabLayoutMediator= new TabLayoutMediator(tabs, pager, (tab, position) -> {
            if(position==3){
                tab.setText(R.string.text_periods);
            }
            else if(position==2){
                tab.setText(R.string.text_countries);
            }
            else if(position==1){
                tab.setText(R.string.text_authors);
            }
            else {
                tab.setText(R.string.text_quotes);
            }
            tabs.animate();
        });
        tabLayoutMediator.attach();

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        // Запускаем задачу через 5 секунд

        scheduler.schedule(() -> runOnUiThread(this::collapseCard), 5, TimeUnit.SECONDS);

    }

    public void collapseCard(){
         if(rqCollapesed){
             expandAnimation = AnimationUtils.loadAnimation(this, R.anim.expand_item);
             expandAnimation.setAnimationListener(this);
             randCard.startAnimation(expandAnimation);
             //tvRandAuth.startAnimation(expandAnimation);

         }
         else{
             collapseAnimation = AnimationUtils.loadAnimation(this, R.anim.collapsing_item);
             collapseAnimation.setAnimationListener(this);
             randCard.startAnimation(collapseAnimation);
             //tvRandAuth.startAnimation(collapseAnimation);



         }
//         else{
//            tvRandQuote.setMaxLines(30);
//            tvRandQuote.setText(randomText);
//             tvRandAuth.setHeight(50);
//            tvRandAuth.setVisibility(View.VISIBLE);
//            arrow.setVisibility(View.VISIBLE);
//            arrow.setImageResource(R.drawable.arrow_up);
//            rqCollapesed = false;
//        }
    }

    /**
     * @param animation The started animation.
     */
    @Override
    public void onAnimationStart(Animation animation) {
        if(animation.equals(expandAnimation)){
            tvRandQuote.setMaxLines(30);
            tvRandQuote.setText(randomText);
            tvRandAuth.setHeight(50);
            tvRandAuth.setVisibility(View.VISIBLE);
            arrow.setImageResource(R.drawable.arrow_up);
            rqCollapesed = false;
        }
    }

    /**
     * @param animation The animation which reached its end.
     */
    @Override
    public void onAnimationEnd(Animation animation) {
        if(animation.equals(collapseAnimation)){
            randomText = tvRandQuote.getText().toString();
            tvRandQuote.setMaxLines(1);

            tvRandQuote.setHeight(0);

            tvRandAuth.setHeight(0);
            tvRandAuth.setVisibility(View.INVISIBLE);
            arrow.setImageResource(R.drawable.arrow_down);
            rqCollapesed = true;
        }
    }

    /**
     * @param animation The animation which was repeated.
     */
    @Override
    public void onAnimationRepeat(Animation animation) {

    }
}