package com.binarybardbd.snakesofbangladesh.listfragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.binarybardbd.snakesofbangladesh.R;

public class AboutAppFragment extends Fragment {
    TextView credittext;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_about_app, container, false);

        credittext = view.findViewById(R.id.credittext);

        String formattedText1 = "সবি শেষ, সকল কৃতজ্ঞতা মহান আল্লাহ পাকের প্রতি এবং সেই সাথে ধন্যবাদ জানাই বন্যপ্রাণী সংরক্ষণ ও উদ্ধারে যারা সহপ্রণোদিত হয়ে নিরলস ভাবে কাজ করে যাচ্ছেন তাদের সকলকে।<br><br>" +
                "বিশেষ কৃতজ্ঞতা <i>Wildlife And Snake Rescue Team In Bangladesh (WSRTBD)</i> এর প্রতি। তাদের আন্তরিক সহযোগিতায় অ্যাপ এর কাজ সুচারুরূপে সম্পন্ন করা সহজ হয়েছে।";
        credittext.setText(Html.fromHtml(formattedText1, Html.FROM_HTML_MODE_LEGACY));

        return view;
    }
}