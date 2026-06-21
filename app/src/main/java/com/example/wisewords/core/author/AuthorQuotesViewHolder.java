package com.example.wisewords.core.author;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wisewords.R;
import com.example.wisewords.dao.Repo;
import com.example.wisewords.entity.Author;
import com.example.wisewords.entity.Quote;
import com.example.wisewords.util.Func;
import com.example.wisewords.util.ShareActivity;
import com.google.android.material.snackbar.Snackbar;

import java.util.concurrent.ExecutionException;

public class AuthorQuotesViewHolder extends RecyclerView.ViewHolder {
    Repo repo;
    TextView qText;
    ImageButton btnShare,btnCopy,btnColl;
    Context context;
    boolean check = false;
    final String LT = "myLog";

    public AuthorQuotesViewHolder(@NonNull View itemView, Context context) {
        super(itemView);
        qText = itemView.findViewById(R.id.a_quote_text);
        btnShare = itemView.findViewById(R.id.btn_share);
        btnCopy = itemView.findViewById(R.id.btn_copy);
        btnColl = itemView.findViewById(R.id.btn_to_collection);
        this.context = context;
        repo = Repo.getInstance(context);
    }

    public void bind(Quote quote) {
        Author author = repo.getAuthor(quote.getAuthor_id());
        qText.setText(quote.getText());
        long quoteInColl = quote.getInCollection();
        System.out.println("Collection ID is " + quoteInColl);
        btnColl.setImageResource(quote.getCollImg());
        if(quoteInColl >0){
            check = true;

            System.out.println("QuoteViewHolder -> quot in coll " + quote.getInCollection() + "; text = " + quote.getText());
        }

        btnColl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {

                    if(!check) {
                        System.out.println("QuoteViewHolder -> checkForCollection : " + check);
                        Func.showInputDialog(context, quote);
                    }else{
                        Func.removeFromCollection(context,quote);

                    }
                } catch (ExecutionException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String copyText = quote.getText() + '\n' + author.getNameShort();
                ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clipData = ClipData.newPlainText("Quot",
                        copyText );
                clipboardManager.setPrimaryClip(clipData);
                Snackbar snackbar = Snackbar
                        .make(itemView, "Цитата скопирована в буфер обмена",
                                Snackbar.LENGTH_LONG);
                snackbar.show();
            }
        });


        final Quote quoteToShare = quote;
        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(LT,"=AuthorPageFragment --- Button share clicked -> v : " + v.getTransitionName());

                Intent intent = new Intent(context, ShareActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra("author_name", author.getNameShort());
                intent.putExtra("image", author.getImage());
                intent.putExtra("details", author.getYears());
                intent.putExtra("quote", quoteToShare.getText());
                Log.d(LT,"=AuthorPageFragment --- Button share clicked -> end = Intent: " + intent);
                context.startActivity(intent);
            }
        } );
    }

    static AuthorQuotesViewHolder create(ViewGroup parent) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.author_quote, parent, false);


        return new AuthorQuotesViewHolder(view, parent.getContext());
    }
}
