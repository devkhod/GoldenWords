package com.example.wisewords.core.quote;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;
import static androidx.core.content.ContextCompat.startActivity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wisewords.R;
import com.example.wisewords.core.author.AuthorActivity;
import com.example.wisewords.core.search.SearchRVAdapter;
import com.example.wisewords.dao.Repo;
import com.example.wisewords.entity.Author;
import com.example.wisewords.entity.Country;
import com.example.wisewords.entity.Quote;
import com.example.wisewords.model.CollectionViewModel;
import com.example.wisewords.model.QuoteViewModel;
import com.example.wisewords.util.Func;
import com.example.wisewords.util.ShareActivity;
import com.google.android.material.snackbar.Snackbar;

import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;

public class QuoteViewHolder  extends RecyclerView.ViewHolder{
    Repo repo;
    Context statContext;
    CardView quoteCard;
    ImageButton btnShare,btnCopy,btnColl;
    TextView authorName, authorDetails, quoteText;
    ImageView authorImg;
    final CollectionViewModel cModel;
    QuoteViewModel qModel;

    LinearLayout authorLayout;

    public QuoteViewHolder(@NonNull View itemView, Context context) {
        super(itemView);

       // this.context = context;

        statContext = context;
        quoteCard = itemView.findViewById(R.id.item_main_card);
        btnShare = itemView.findViewById(R.id.btn_share);
        btnCopy = itemView.findViewById(R.id.btn_copy);
        btnColl = itemView.findViewById(R.id.btn_to_collection);
        authorName = itemView.findViewById(R.id.quote_item_author_name);
        authorDetails = itemView.findViewById(R.id.quote_item_country);
        authorImg = itemView.findViewById(R.id.quote_item_img);
        quoteText = itemView.findViewById(R.id.quote_item_text);
        authorLayout = itemView.findViewById(R.id.quote_item_author_layout);
        repo = Repo.getInstance(context);
        cModel = new ViewModelProvider((ViewModelStoreOwner)context).get(CollectionViewModel.class);
        qModel = new ViewModelProvider((ViewModelStoreOwner)context).get(QuoteViewModel.class);

    }

    public void bind(Quote quote, String query) {

        qModel.getQuote(quote.getId()).observe((LifecycleOwner) statContext, quote1 -> {
            Author author = repo.getAuthor(quote1.getAuthor_id());
            Country country = repo.getCountry(author.getCountryId());
            String details = author.getYears() + ",  " + country.getName();
            Log.d("LOGY", "--QuoteViewHolder--- Quote-->> author_id = " + quote1.getAuthor_id() + '\n');
            authorLayout.setOnClickListener(view -> {
                Intent intent = new Intent(statContext, AuthorActivity.class);
                intent.putExtra("name", author.getNameShort());
                intent.addFlags(FLAG_ACTIVITY_NEW_TASK);
                startActivity(statContext, intent, null);
            });
            try(InputStream inputStream = statContext.getAssets().open(author.getImage() + ".jpg")){
                Drawable drawable = Drawable.createFromStream(inputStream, null);
                authorImg.setImageDrawable(drawable);

            }
            catch (IOException e){
                e.printStackTrace();
            }

            authorName.setText(SearchRVAdapter.highlightSubstring(author.getNameShort(), query));
            authorDetails.setText(details);
            quoteText.setText(SearchRVAdapter.highlightSubstring(quote1.getText(),query));
            long quoteInColl = quote1.getInCollection();
            System.out.println("Collection ID is " + quoteInColl);
            btnCopy.setOnClickListener(v -> {
                String copyText = quote1.getText() + '\n' + author.getNameShort();
                ClipboardManager clipboardManager = (ClipboardManager) statContext.getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clipData = ClipData.newPlainText("Quot",
                        copyText );
                clipboardManager.setPrimaryClip(clipData);
                Snackbar snackbar = Snackbar
                        .make(itemView, "Цитата скопирована в буфер обмена",
                                Snackbar.LENGTH_LONG);
                snackbar.show();
            });
            btnColl.setImageResource(quote1.getCollImg());
            btnColl.setOnClickListener(view -> {
                try {
                    boolean check = cModel.checkForCollection(quote1.getId());
                    if(!check) {
                        System.out.println("QuoteViewHolder -> checkForCollection : " + check);
                        Func.showInputDialog(statContext, quote1);
                    }else{
                        Func.removeFromCollection(statContext, quote1);

                    }
                } catch (ExecutionException | InterruptedException e) {
                    throw new RuntimeException(e);
                }

            });
            btnShare.setOnClickListener(view -> {

                Intent intent = new Intent(statContext, ShareActivity.class);
                intent.putExtra("author_name",author.getNameShort());
                intent.putExtra("image", author.getImage());
                intent.putExtra("details",details);
                intent.putExtra("quote", quote1.getText());
                startActivity(statContext,intent, null);
            });
        });


    }

    static QuoteViewHolder create(ViewGroup parent,Context context) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.quote_item, parent, false);


        return new QuoteViewHolder(view, context);
    }


}
