package com.binarybardbd.snakesofbangladesh.listfragments;

import static androidx.browser.customtabs.CustomTabsClient.getPackageName;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.allfragments.AllFregmentsActivity;

public class MenuFragment extends Fragment {
    RelativeLayout aboutapp, privacy, wildlifeact, shareapp, contactus, rateus;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_menu, container, false);

        aboutapp = view.findViewById(R.id.aboutapp);
        shareapp = view.findViewById(R.id.shareapp);


        aboutapp.setOnClickListener(V -> {
            Intent intent = new Intent(getActivity(), SearchFragmentActivity.class);
            intent.putExtra("load_fragment", "AboutAppFragment");
            startActivity(intent);
            requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        shareapp.setOnClickListener(V -> {

            // The URL of your app on the Google Play Store
            String appPackageName = getActivity().getPackageName(); // This gets your app's package name dynamically
            String appLink = "https://play.google.com/store/apps/details?id=" + appPackageName;

            // Create an Intent to share the app
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Check out this amazing app!");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Hey, check out this app: " + appLink);

            // Use the chooser to allow the user to choose their preferred app to share with
            Intent chooser = Intent.createChooser(shareIntent, "Share app via");
            startActivity(chooser);

        });

        return view;
    }
}