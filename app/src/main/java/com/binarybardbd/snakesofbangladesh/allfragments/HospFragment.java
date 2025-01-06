package com.binarybardbd.snakesofbangladesh.allfragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.listfragments.SearchFragmentActivity;

public class HospFragment extends Fragment {
    CardView medicalcollage, zelasadar;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_hosp, container, false);

        medicalcollage = view.findViewById(R.id.medicalcollage);
        zelasadar = view.findViewById(R.id.zelasadar);

        medicalcollage.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), SearchFragmentActivity.class);
            intent.putExtra("load_fragment", "MediHospListFragment");
            startActivity(intent);
            requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        zelasadar.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), SearchFragmentActivity.class);
            intent.putExtra("load_fragment", "ZelaHospListFragment");
            startActivity(intent);
            requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        return view;
    }
}