package com.binarybardbd.snakesofbangladesh.allfragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.binarybardbd.snakesofbangladesh.R;
import com.bumptech.glide.Glide;

public class RescuerRequestFragment extends Fragment {
    TextView name, detail;
    ImageView image, poster;
    AppCompatButton fbpg, fbgrp, regbtn;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_rescuer_request, container, false);

        image = view.findViewById(R.id.image);
        name = view.findViewById(R.id.name);
        detail = view.findViewById(R.id.detail);
        poster = view.findViewById(R.id.poster);
        fbpg = view.findViewById(R.id.fbpg);
        fbgrp = view.findViewById(R.id.fbgrp);
        regbtn = view.findViewById(R.id.regbtn);

        Bundle bundle = getArguments();
        if (bundle != null) {
            String image = bundle.getString("image");
            String name = bundle.getString("name");
            String poster = bundle.getString("poster");
            String detail = bundle.getString("detail");
            String regUrl = bundle.getString("regUrl");
            String fbpg = bundle.getString("fbpg");
            String fbgrp = bundle.getString("fbgrp");


            this.name.setText(name);
            this.detail.setText(detail);

            Glide.with(this).load(image).into(this.image);
            Glide.with(this).load(poster).into(this.poster);

            this.fbpg.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/" + fbpg));
                startActivity(intent);
            });
            this.fbgrp.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/groups/" + fbgrp));
                startActivity(intent);
            });
            this.regbtn.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(regUrl));
                startActivity(intent);
            });

        }

        return view;
    }
}