package com.example.wisewords.core.author;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;
import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wisewords.R;
import com.example.wisewords.core.search.SearchRVAdapter;
import com.example.wisewords.entity.Author;

import java.io.IOException;
import java.io.InputStream;


public class AuthorViewHolder  extends RecyclerView.ViewHolder{
    Context context;
    ImageView authorImg;
    TextView authorName, authorDetails;
    CardView authorCard;

    public AuthorViewHolder(@NonNull View itemView, Context context) {
        super(itemView);
        this.context = context;
        authorImg = itemView.findViewById(R.id.author_item_img);
        authorName = itemView.findViewById(R.id.author_item_author_name);
        authorDetails = itemView.findViewById(R.id.author_item_author_details);
        authorCard = itemView.findViewById(R.id.author_card);
    }

    public void bind(Author author, String string) {
        try(InputStream inputStream = context.getAssets().open(author.getImage() + ".jpg")){
            Drawable drawable = Drawable.createFromStream(inputStream, null);
            authorImg.setImageDrawable(drawable);
            authorImg.setScaleType(ImageView.ScaleType.FIT_XY);
            authorCard.setOnClickListener(view -> {
                Intent intent = new Intent(context, AuthorActivity.class);
                intent.putExtra("name", author.getNameShort());
                intent.addFlags(FLAG_ACTIVITY_NEW_TASK);
                startActivity(context, intent, null);
            });
        }
        catch (IOException e){
            e.printStackTrace();
        }

        authorName.setText(SearchRVAdapter.highlightSubstring(author.getNameShort(),string));
        authorDetails.setText(author.getYears());
    }

    static AuthorViewHolder create(ViewGroup parent) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.author_item, parent, false);
        return new AuthorViewHolder(view, parent.getContext());
    }
}
