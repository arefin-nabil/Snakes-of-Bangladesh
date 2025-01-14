package com.binarybardbd.snakesofbangladesh.allfragments;

import static android.content.Intent.getIntent;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.binarybardbd.snakesofbangladesh.R;
import com.bumptech.glide.Glide;
import com.github.chrisbanes.photoview.PhotoView;

public class PhotoViewFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_photo_view, container, false);

        PhotoView photoView = view.findViewById(R.id.photo_view);

        Bundle bundle = getArguments();
        if (bundle != null) {
            String imageUrl = bundle.getString("image");

            if (imageUrl != null) {
                Glide.with(this)
                        .load(imageUrl)
                        .into(photoView);
            }
        }




        return view;
    }
}