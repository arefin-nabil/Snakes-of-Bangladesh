package com.binarybardbd.snakesofbangladesh.allfragments;

import static android.content.Intent.getIntent;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.listfragments.SearchFragmentActivity;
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
            String simage1 = bundle.getString("image1");
            String simage2 = bundle.getString("image2");
            String simage3 = bundle.getString("image3");


            if (simage1 == null || simage1.isEmpty()) {
                image1.setVisibility(View.GONE);
            } else {
                image1.setVisibility(View.VISIBLE);
                Glide.with(this).load(simage1).into(this.image1);
            }

            if (simage2 == null || simage2.isEmpty()) {
                image2.setVisibility(View.GONE);
            } else {
                image2.setVisibility(View.VISIBLE);
                Glide.with(this).load(simage2).into(this.image2);
            }

            if (simage3 == null || simage3.isEmpty()) {
                image3.setVisibility(View.GONE);
            } else {
                image3.setVisibility(View.VISIBLE);
                Glide.with(this).load(simage3).into(this.image3);
            }

            if (identity == null || identity.isEmpty()) {
                textView3.setVisibility(View.GONE);
            } else {
                textView3.setVisibility(View.VISIBLE);
                textView3.setText(identity);
            }

            if (detail == null || detail.isEmpty()) {
                textView4.setVisibility(View.GONE);
            } else {
                textView4.setVisibility(View.VISIBLE);
                textView4.setText(detail);
            }

            if (ending == null || ending.isEmpty()) {
                textView5.setVisibility(View.GONE);
            } else {
                textView5.setVisibility(View.VISIBLE);
                textView5.setText(ending);
            }



            textView.setText(snakebangname);
            textView1.setText(snakeengname);
            textView2.setText(snakesciname);





            image1.setOnClickListener(v -> {
                Intent intent = new Intent(requireContext(), SearchFragmentActivity.class);
                intent.putExtra("load_fragment", "PhotoView");
                intent.putExtra("image", simage1);
                startActivity(intent);
                getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            });

            image2.setOnClickListener(v -> {
                Intent intent = new Intent(requireContext(), SearchFragmentActivity.class);
                intent.putExtra("load_fragment", "PhotoView");
                intent.putExtra("image", simage2);
                startActivity(intent);
                getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            });

            image3.setOnClickListener(v -> {
                Intent intent = new Intent(requireContext(), SearchFragmentActivity.class);
                intent.putExtra("load_fragment", "PhotoView");
                intent.putExtra("image", simage3);
                startActivity(intent);
                getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            });

        }








        return view;
    }
}