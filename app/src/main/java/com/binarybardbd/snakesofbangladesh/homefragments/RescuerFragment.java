package com.binarybardbd.snakesofbangladesh.homefragments;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.listfragments.ListFragmentActivity;


public class RescuerFragment extends Fragment {
    private LinearLayout callicon1, callicon2, callicon3, callicon4;
    private AppCompatButton seemorebtn, reqrescuer;
    private String[] contactNum = {"01722938276", "01718414517", "01710364864", "01614589111"};

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_rescuer, container, false);

        seemorebtn = view.findViewById(R.id.seemorebtn);
        reqrescuer = view.findViewById(R.id.reqrescuer);
        callicon1 = view.findViewById(R.id.callicon1);
        callicon2 = view.findViewById(R.id.callicon2);
        callicon3 = view.findViewById(R.id.callicon3);
        callicon4 = view.findViewById(R.id.callicon4);

        //================= See more button ============================
        seemorebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), ListFragmentActivity.class);
                intent.putExtra("load_fragment", "RescuerListFragment");
                startActivity(intent);
                requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });
        //================= See more button ============================

        //================= Rescuer request button ============================
        reqrescuer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), ListFragmentActivity.class);
                intent.putExtra("load_fragment", "BerescuerFragment");
                startActivity(intent);
                requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });
        //================= Rescuer Request button ============================

        callicon1.setOnClickListener(v -> callNumber(contactNum[0]));
        callicon2.setOnClickListener(v -> callNumber(contactNum[1]));
        callicon3.setOnClickListener(v -> callNumber(contactNum[2]));
        callicon4.setOnClickListener(v -> callNumber(contactNum[3]));

        return view;
    }
    private void callNumber(String number) {

        String phoneNumber = "tel:" + number;
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);
        dialIntent.setData(Uri.parse(phoneNumber));

        // Show chooser for dialer apps
        Intent chooser = Intent.createChooser(dialIntent, "Choose a dialer");

        if (dialIntent.resolveActivity(getActivity().getPackageManager()) != null) {
            startActivity(chooser);
        } else {
            // Copy to clipboard if no dialer apps exist
            ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("phone number", number);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(getContext(), "No dialer app found. Number copied to clipboard.", Toast.LENGTH_LONG).show();
        }

    }

}