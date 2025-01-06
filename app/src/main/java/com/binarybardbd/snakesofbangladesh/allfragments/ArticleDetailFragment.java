package com.binarybardbd.snakesofbangladesh.allfragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.binarybardbd.snakesofbangladesh.R;
import com.bumptech.glide.Glide;

public class ArticleDetailFragment extends Fragment {
    ImageView authorimage, coverimg;
    AppCompatButton facebook;
    TextView text1, text2, articletitel, authordes, authorname;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_article_detail, container, false);

        authorimage = view.findViewById(R.id.authorimage);
        text1 = view.findViewById(R.id.text1);
        text2 = view.findViewById(R.id.text2);
        articletitel = view.findViewById(R.id.articletitel);
        authordes = view.findViewById(R.id.authordes);
        authorname = view.findViewById(R.id.authorname);
        coverimg = view.findViewById(R.id.coverimg);
        facebook = view.findViewById(R.id.facebook);

        Bundle bundle = getArguments();
        if (bundle != null) {

            String coverimg = bundle.getString("coverimg");
            String title = bundle.getString("title");
            String author = bundle.getString("author");
            String authorimg = bundle.getString("authorimg");
            String authordesc = bundle.getString("authordesc");
            String text1 = bundle.getString("text1");
            String text2 = bundle.getString("text2");
            String sfacebook = bundle.getString("facebook");


            Glide.with(this).load(coverimg).into(this.coverimg);
            Glide.with(this).load(authorimg).fitCenter().circleCrop().placeholder(R.drawable.loadingimg).into(this.authorimage);

            articletitel.setText(title);
            authorname.setText(author);
            authordes.setText(authordesc);
            this.text1.setText(text1);
            this.text2.setText(text2);

            facebook.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/" + sfacebook));
                startActivity(intent);
            });
        }

        return view;
    }
}