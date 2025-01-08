package com.binarybardbd.snakesofbangladesh.listfragments;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
<<<<<<< HEAD
import androidx.appcompat.widget.AppCompatButton;
=======
>>>>>>> 8951e4c15714e551f1f1c9e7140b96dcb1b58c62
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;

import com.binarybardbd.snakesofbangladesh.R;

public class MenuFragment extends Fragment {
    RelativeLayout aboutapp, privacy, wildlifeact, shareapp, contactus, rateus;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_menu, container, false);

        aboutapp = view.findViewById(R.id.aboutapp);
        shareapp = view.findViewById(R.id.shareapp);
        privacy = view.findViewById(R.id.privacy);
        wildlifeact = view.findViewById(R.id.wildlifeact);
        contactus = view.findViewById(R.id.contactus);
        rateus = view.findViewById(R.id.rateus);


        aboutapp.setOnClickListener(V -> {
            Intent intent = new Intent(getActivity(), SearchFragmentActivity.class);
            intent.putExtra("load_fragment", "AboutAppFragment");
            startActivity(intent);
            requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        shareapp.setOnClickListener(V -> shareapp());
        rateus.setOnClickListener(V -> openPlayStore());
        privacy.setOnClickListener(V -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://sites.google.com/view/nabilprivacypolicy/home"));
            startActivity(intent);
        });
        wildlifeact.setOnClickListener(V -> showWildlifeActDialog());
        contactus.setOnClickListener(V -> showContactUsDialog());


        return view;
    }

    private void shareapp(){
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
    }

    private void openPlayStore() {
        String packageName = getActivity().getPackageName(); // Get your app's package name dynamically
        try {
            // Direct link to the Play Store app
            startActivity(new Intent(Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=" + packageName)));
        } catch (ActivityNotFoundException e) {
            // Fallback to browser if Play Store app is unavailable
            startActivity(new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
        }
    }

    private void showWildlifeActDialog() {
        // Inflate the custom layout
        LayoutInflater inflater = getLayoutInflater();
        android.view.View customView = inflater.inflate(R.layout.wildlifeactdialog, null);

        Button closebutton = customView.findViewById(R.id.closebutton);

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setView(customView);
        AlertDialog dialog = builder.create();

        // background transparent
        // Set background transparent
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        }

        // dialog btn workable
        closebutton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.arefinnabil.site/imageresource/Wildlife%20Act%202012.pdf"));
            startActivity(intent);
            dialog.dismiss();

        });

        dialog.show();
    }

    private void showContactUsDialog() {
        // Inflate the custom layout
        LayoutInflater inflater = getLayoutInflater();
        android.view.View customView = inflater.inflate(R.layout.contactusdialog, null);

<<<<<<< HEAD
        AppCompatButton emailbutton = customView.findViewById(R.id.emailbutton);
=======
        Button emailbutton = customView.findViewById(R.id.emailbutton);
>>>>>>> 8951e4c15714e551f1f1c9e7140b96dcb1b58c62

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setView(customView);
        AlertDialog dialog = builder.create();

        // background transparent
        // Set background transparent
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        }

        // dialog btn workable
        emailbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open email app with predefined email
                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"infosbd@binarybardbd.com"}); // Recipient
                intent.putExtra(Intent.EXTRA_SUBJECT, "Default Subject");

                try {
                    startActivity(intent);
                } catch (android.content.ActivityNotFoundException ex) {
                    // Handle the case where Gmail is not installed
                    Intent fallbackIntent = new Intent(Intent.ACTION_SENDTO);
                    fallbackIntent.setData(Uri.parse("mailto:infosbd@binarybardbd.com"));
                    startActivity(Intent.createChooser(fallbackIntent, "Send Email"));
                }
                dialog.dismiss();
            }
        });

        dialog.show();
    }


}