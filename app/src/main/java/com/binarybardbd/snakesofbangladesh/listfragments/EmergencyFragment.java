package com.binarybardbd.snakesofbangladesh.listfragments;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.binarybardbd.snakesofbangladesh.R;

public class EmergencyFragment extends Fragment {
    private String[] emergencyNumbers = {"999", "333", "16163", "1090", "16430"};
    private LinearLayout callicon, callicon1, callicon2, callicon3, callicon4;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_emergency, container, false);

        callicon = view.findViewById(R.id.callicon);
        callicon1 = view.findViewById(R.id.callicon1);
        callicon2 = view.findViewById(R.id.callicon2);
        callicon3 = view.findViewById(R.id.callicon3);
        callicon4 = view.findViewById(R.id.callicon4);
        Button seemorebtn = view.findViewById(R.id.seemorebtn);

        seemorebtn.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://bangladesh.gov.bd/site/page/aaebba14-f52a-4a3d-98fd-a3f8b911d3d9"));
            startActivity(intent);
        });

        callicon.setOnClickListener(v -> callNumber(emergencyNumbers[0]));
        callicon1.setOnClickListener(v -> callNumber(emergencyNumbers[1]));
        callicon2.setOnClickListener(v -> callNumber(emergencyNumbers[2]));
        callicon3.setOnClickListener(v -> callNumber(emergencyNumbers[3]));
        callicon4.setOnClickListener(v -> callNumber(emergencyNumbers[4]));


        return view;
    }

    private void callNumber(String number) {
        String phoneNumber = "tel:" + number;
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);
        dialIntent.setData(Uri.parse(phoneNumber));

        if (dialIntent.resolveActivity(getActivity().getPackageManager()) != null) {
            startActivity(dialIntent);
        } else {
            ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("phone number", number);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(getContext(), "No dialer app found. Number copied to clipboard.", Toast.LENGTH_LONG).show();
        }
    }
}