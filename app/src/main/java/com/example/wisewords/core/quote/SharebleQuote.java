package com.example.wisewords.core.quote;

import static androidx.core.content.ContextCompat.startActivity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;

import com.example.wisewords.R;
import com.example.wisewords.dao.Repo;
import com.example.wisewords.entity.Author;
import com.example.wisewords.entity.Quote;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class SharebleQuote {

    private Repo repo;
    private Quote quote;
    private Author author;
    private View layout;
    private String message;
    ViewGroup vg;
    CardView quoteCard;
    private Context context;
    String fileName;
    File file;
    Activity activity;
    private static final int REQUEST_CODE_SHARE = 1;
    private final char EOL = '\n';

    public SharebleQuote(Activity a,Context ctxt,Quote q) {
        this.context = ctxt;
        this.repo = Repo.getInstance(context);
        this.quote = q;
        this.activity = a;
        author = repo.getAuthor(quote.getAuthor_id());
        layout = View.inflate(context,R.layout.quote_item,vg);
        TextView quoteText= layout.findViewById(R.id.quote_item_text);

        TextView authorName = layout.findViewById(R.id.quote_item_author_name);
        ImageView authorImg = layout.findViewById(R.id.quote_item_img);
        TextView authorDetails = layout.findViewById(R.id.quote_item_country);
        authorName.setText(author.getNameShort());
        authorDetails.setText(author.getYears());
        try(InputStream inputStream = context.getAssets().open(author.getImage() + ".jpg")){
            Drawable drawable = Drawable.createFromStream(inputStream, null);
            authorImg.setImageDrawable(drawable);

        }
        catch (IOException e){
            e.printStackTrace();
        }
        quoteText.setText(quote.getText());
        quoteCard = layout.findViewById(R.id.item_main_card);
        this.message = "ShareQuote: ";
    }
    public Bitmap createBitmap(CardView card) {
        Bitmap bitmap = Bitmap.createBitmap(card.getWidth(), card.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        card.draw(canvas);
        return bitmap;
    }

    public void shareImage(Bitmap bitmap) {
        fileName = "quote_" + quote.getId();
        File tempFile = new File(Environment.getExternalStorageDirectory() + "/Pictures/" + fileName  + ".jpg");
        this.message = this.message + tempFile.getAbsolutePath() + ";" + EOL;
        try (FileOutputStream out = new FileOutputStream(tempFile)) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
            out.flush();
            file = tempFile;
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        // Получение Uri файла
        Uri contentUri = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider", tempFile);

       // startActivity(context,Intent.createChooser(shareIntent, "Поделиться"),null);
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("image/png");
        shareIntent.putExtra(Intent.EXTRA_STREAM, contentUri);
        shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(context,Intent.createChooser(shareIntent, "Поделиться"),null);

    }



    public String getMessage() {
        return message;
    }

    public void deleteFile(){
        if(file.exists()&&file != null){
            if(file.delete()){
                this.message = this.message + "Файл удален" + EOL;
            }
        }

    }











}
