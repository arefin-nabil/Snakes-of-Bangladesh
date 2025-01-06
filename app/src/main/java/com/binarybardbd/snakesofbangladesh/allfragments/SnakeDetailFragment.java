package com.binarybardbd.snakesofbangladesh.allfragments;

import static android.content.Intent.getIntent;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.binarybardbd.snakesofbangladesh.R;
import com.bumptech.glide.Glide;

public class SnakeDetailFragment extends Fragment {
    TextView textView, textView1, textView2, textView3, textView4, textView5;
    ImageView image1, image2, image3;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_snake_detail, container, false);

        textView = view.findViewById(R.id.textView);
        textView1 = view.findViewById(R.id.textView1);
        textView2 = view.findViewById(R.id.textView2);
        textView3 = view.findViewById(R.id.textView3);
        textView4 = view.findViewById(R.id.textView4);
        textView5 = view.findViewById(R.id.textView5);
        image1 = view.findViewById(R.id.image1);
        image2 = view.findViewById(R.id.image2);
        image3 = view.findViewById(R.id.image3);


        // Retrieve data from arguments
        Bundle bundle = getArguments();
        if (bundle != null) {
            String snakebangname = bundle.getString("snakebangname");
            String snakeengname = bundle.getString("snakeengname");
            String snakesciname = bundle.getString("snakesciname");
            String identity = bundle.getString("identity");
            String detail = bundle.getString("detail");
            String ending = bundle.getString("ending");
            String image1 = bundle.getString("image1");
            String image2 = bundle.getString("image2");
            String image3 = bundle.getString("image3");


            Glide.with(this).load(image1).into(this.image1);
            Glide.with(this).load(image2).into(this.image2);
            Glide.with(this).load(image3).into(this.image3);


            textView.setText(snakebangname);
            textView1.setText(snakeengname);
            textView2.setText(snakesciname);
            textView3.setText(identity);
            textView4.setText(detail);
            textView5.setText(ending);

        }




        return view;
    }
}