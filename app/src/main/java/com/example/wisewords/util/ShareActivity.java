package com.example.wisewords.util;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.wisewords.R;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class ShareActivity extends AppCompatActivity implements View.OnClickListener {
    String quote;
    String aName;
    String details, copyrightText;
    String img;
    CardView card;
    TextView tvName, tvDetails, tvQuote, tvCopyright, tvTextQuote, tvTextName;
    ImageView image;
    Button sendText, sendImage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_share);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        card = findViewById(R.id.item_main_card);
        tvName = findViewById(R.id.quote_item_author_name);
        tvDetails = findViewById(R.id.quote_item_country);
        tvCopyright = findViewById(R.id.copyright_text);
        tvQuote = findViewById(R.id.quote_item_text);
        image = findViewById(R.id.quote_item_img);
        tvTextQuote = findViewById(R.id.sharing_quote_text);
        tvTextName = findViewById(R.id.sharing_quote_author);
        sendText = findViewById(R.id.btn_send_text);
        sendImage =findViewById(R.id.btn_send_image);
        sendImage.setOnClickListener(this);
        sendText.setOnClickListener(this);

        Intent intent = getIntent();
        aName = intent.getStringExtra("author_name");
        details = intent.getStringExtra("details");
        img = intent.getStringExtra("image");
        quote = intent.getStringExtra("quote");
        tvTextName.setText(aName);
        copyrightText = "Мобильное приложение 'Золотые слова'";

        tvTextName.setText(aName);
        tvTextQuote.setText(quote);
        tvName.setText(aName);
        tvDetails.setText(details);
        tvQuote.setText(quote);
        try(InputStream inputStream = getAssets().open(img + ".jpg")){
            Drawable drawable = Drawable.createFromStream(inputStream, null);
            image.setImageDrawable(drawable);

        }
        catch (IOException e){
            e.printStackTrace();
        }

        tvCopyright.setText(copyrightText);
    }

    /**
     * Called when a view has been clicked.
     *
     * @param v The view that was clicked.
     */
    @Override
    public void onClick(View v) {
        if(v.getId()==R.id.btn_send_text){
            sendAsText();
        }
        else if(v.getId()==R.id.btn_send_image){
            try {
                sendAsImage();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }

    private void sendAsImage() throws IOException {
        Bitmap bitmap = Bitmap.createBitmap(card.getWidth(), card.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        card.draw(canvas);
        String fileName = "quote";

        //File tempFile = new File(getCacheDir(), "shared_image.png");
       File tempFile = new File(Environment.getExternalStorageDirectory() + "/Pictures/" + fileName + ".jpg");
       tempFile.delete();
       // File tempFile = File.createTempFile( fileName, ".png", getFilesDir());
//        try  {
//            FileOutputStream out = new FileOutputStream(tempFile);
//            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
//            out.flush();
//            out.close();
//        } catch (IOException e) {
//            e.printStackTrace();
//            return;
//        }

        String path = MediaStore.Images.Media.insertImage(getContentResolver(), bitmap, "quote", "Приложение 'Мудрые слова'");
       // Uri uri = Uri.parse(path);
        // Получение Uri файла
       // Uri contentUri = Uri.fromFile(tempFile);
        Uri contentUri1 = Uri.parse(path);
        //System.out.println("Uri.fromFile - " + contentUri);
        System.out.println("Uri.parse - " + contentUri1);
        // Создание Intent для отправки
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("image/png");
        shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        shareIntent.putExtra(Intent.EXTRA_STREAM, contentUri1);

        Intent chooserIntent = Intent.createChooser(shareIntent, "Отправить с помощью");
        chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(chooserIntent,null);
        finish();
    }

    private void sendAsText() {
        String sharingQuote = quote +
                "\n\n" + aName;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        shareIntent.setType("text/*");
        shareIntent.putExtra(Intent.EXTRA_TEXT,sharingQuote);
        Intent chooserIntent = Intent.createChooser(shareIntent, "Отправить с помощью");
        chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

        startActivity(chooserIntent,null);
    }

}