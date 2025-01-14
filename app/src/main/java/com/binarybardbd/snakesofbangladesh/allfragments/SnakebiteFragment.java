package com.binarybardbd.snakesofbangladesh.allfragments;

import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.binarybardbd.snakesofbangladesh.R;
import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.HashMap;

public class SnakebiteFragment extends Fragment {
    RecyclerView recyclerView;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    HashMap<String, String> hashMap;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_snakebite, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);

        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(new myAdapter());


        myAdapter adapter = new myAdapter();
        recyclerView.setAdapter(adapter);

        //Hashmap data function
        hashMapdata();

        return view;
    }

    //========================= hashmap data created for recyclerview Starts Here ================================
    private void hashMapdata() {
        hashMap = new HashMap<>();
        hashMap.put("title", "সাপে কাটার পর যা করনীয়");
        hashMap.put("detail", "১. রোগীকে ভয়মুক্ত রাখতে হবে বা আতংকিত হওয়া যাবেনা, কারণ এতে হার্ট অ্যাটাক হওয়ার সম্ভাবনা আছে।\n" +
                "২. রোগীকে শান্ত করে বসাতে হবে এবং দংশিত স্থান যেন বেশি নড়াচড়া না করে তার দিকে লক্ষ রাখতে হবে, হাতে পায়ে কোথাও গিঁট বা বাঁধন দেওয়া যাবেনা\n" +
                "৩. যত দ্রুত সম্ভব হাতে বা পায়ে লাগানো চুড়ি, ঘড়ি, আংটি, নূপুর, তাবিজ ইত্যাদি খুলে ফেলতে হবে।\n" +
                "৪. রোগীকে আক্রান্ত স্থানের বিপরীত পাশ করে শোয়াতে হবে যাতে আক্রান্ত স্থানে চাপ না পড়ে ।\n" +
                "৫. অতি দ্রুত রোগীকে হাসপাতালে নিয়ে যেতে হবে এবং হাসপাতালে পৌছানো অব্দি রোগীকে ঘুমাতে দেওয়া যাবেনা, কোনো কিছু খাওয়ানো যাবেনা।\n" +
                "৬. রোগীর নিশ্বাস বন্ধ হয়ে এলে কৃত্রিম শ্বাস দেয়ার চেষ্টা করতে হবে।\n");
        hashMap.put("resource", "Wildlife and Snake Rescue Team in Bangladesh");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title", "সাপে কাটার পর যা করবেন না");
        hashMap.put("detail","১. সর্পদংশনের পর সাপ মারা ও ধরার পিছনে অযথা সময় নষ্ট করা যাবে না। চিকিৎসার জন্য সাপ চেনার প্রয়োজন নেই।\n" +
                "২. দংশিত স্থানে কোনোরূপ আঁট বাধ দেয়া যাবে না ।\n" +
                "৩. রোগীর দংশিত স্থানে চুন লাগানো যাবে না বা ক্ষতস্থানে সুই কিংবা কোন ব্লেড দিয়ে কেটে রক্ত বের করা যাবে না।\n" +
                "৪. রোগীকে কোনো কিছু খেতে দেয়া যাবে না, যেমন: কাঁচা ডিম, কফি, গোবর, তেঁতুল, বিভিন্ন টক জাতীয় খাবার খাওয়ানো যাবে না। \n" +
                "৫. ওঝার কাছে নিয়ে সময় নষ্ট করা যাবে না। এতে রোগীর মৃত্যুঝুঁকি বাড়বে।\n");
        hashMap.put("resource", "Wildlife and Snake Rescue Team in Bangladesh");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title","সর্পদংশন এড়িয়ে চলার কৌশল");
        hashMap.put("detail","১. ঘর-বাড়ির চারপাশ সর্বদা পরিষ্কার-পরিচ্ছন্ন রাখতে হবে, জঙ্গলময় পরিবেশ তৈরি হওয়ার আগেই ছাটাই করে ফেলতে হবে।\n" +
                "২. ঘর ইঁদুর মুক্ত রাখতে হবে। মূলত ইঁদুর খেতে সাপ লোকালয়ে চলে আসে।\n" +
                "৩. বাড়িতে ইঁদুরের গর্ত বা বিল্ডিংয়ে ফাটলের দেখা মিললে তা ভরাট করে দিতে হবে।\n" +
                "৪. যেখানে সেখানে ইট, কাঠ, লাকড়ির স্তূপ বেশিদিন রাখা যাবে না।\n" +
                "৫. খালি পায়ে চলাচল এড়াতে হবে। কৃষিকাজ করার সময় গামবুট পরিধান করতে হবে।\n" +
                "৬. রাতে চলাচলের সময় টর্চলাইট ব্যবহার করতে হবে।\n" +
                "৭. ঘুমানোর সময় চারদিকে ভালো করে মশারী গুজে ঘুমাতে হবে।\n" +
                "৮. বাড়িতে কুকুর-বিড়াল লালন পালন করলে সাপের উপদ্রব কম হবে।\n");
        hashMap.put("resource","Wildlife and Snake Rescue Team in Bangladesh");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title", "নিউরোটক্সিন বিষের লক্ষণ");
        hashMap.put("detail", "গোখরা, কেউটে, কালাচ প্রভৃতি প্রজাতির সাপের বিষ নিউরোটক্সিন বা স্নায়ুবিনাশী। নিউরোটক্সিন বিষের প্রধান প্রধান লক্ষণসমূহ হলোঃ\n" +
                "১. ক্ষত স্থান ফুলে ওঠে এবং হালকা ব্যথা অনুভূত হয়;\n" +
                "২. প্রচন্ড শ্বাসকষ্ট হয়, চোখে ঝাপসা দেখা, ঘুম ঘুম ভাব ও চোখেরপাতা বন্ধ হয়ে আসে;\n" +
                "৩. হাত-পা অবশ হয়ে যায় ও অচেতন হয়ে পড়ে, ঘাড় সোজা রাখতে পারে না, প্রস্রাব বন্ধ হয়ে যায়;\n" +
                "৪. বমি বমিভাব বা বমি হওয়া;\n" +
                "৫. মুখ দিয়ে লালা ঝরে, খাবার ও ঢোক গিলতে অসুবিধা হয় প্রভৃতি;\n" +
                "৬. তবে অনেক সময় কালাচ প্রজাতির সাপের দংশনে কোন প্রকার ব্যাথা অনুভূত হয়না এবং দংশনের চিহ্ন থাকে না।\n" );
        hashMap.put("resource", "সর্প দংশনে সচেতনতা অ্যাপ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title", "হিমোটক্সিন বিষের লক্ষণ");
        hashMap.put("detail", "চন্দ্রবোড়া, গ্রীন পিট ভাইপারসহ অন্যান্য ভাইপার প্রজাতি সাপের বিষ হিমোটক্সিন যা, রক্ত জমাট বাধা প্রক্রিয়ায় বাধা প্রদান করে। হিমোটক্সিন বিষের প্রধান প্রধান লক্ষণসমূহ হলোঃ\n" +
                "১. ক্ষতস্থান থেকে অনবরত রক্তপাত এবং অস্বাভাবিকভাবে ফুলে ওঠা ও ফোস্কা পড়া;\n" +
                "২. ক্ষতস্থানে প্রচণ্ড ব্যথা অনুভূত হওয়া, কখনো কখনো সারা শরীর ফুলে যাওয়া;\n" +
                "৩. চোখ লাল হয়ে যায় এবং মুখ, নাক, প্রস্রাব, মল ও দাতেঁর গোড়া দিয়ে রক্ত বের হয়;\n" +
                "৪. শরীরের অভ্যন্তরে রক্তক্ষরণের ফলে রোগী অজ্ঞান হয়ে যেতে পারে;\n" +
                "৫. পেটে তীব্র ব্যথা, হৎপিন্ডের স্পন্দন দূর্বল হয়ে যায় এবং কিডনির কার্যকারীতা বিকল হয়ে রোগীর মৃত্যু হয়।\n");
        hashMap.put("resource", "সর্প দংশনে সচেতনতা অ্যাপ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title", "সর্প দংশনের প্রাথমিক চিকিৎসা");
        hashMap.put("detail", "১. রোগীকে মানসিকভাবে শান্ত রাখা;\n" +
                "২. ক্ষতস্থান পরিস্কার পানি দিয়ে পরিস্কার করা;\n" +
                "৩. প্রযোজ্য ক্ষেত্রে সর্প দংশিত স্থানের দুই আঙ্গুল উপরে ক্রেপ ব্যান্ডেজ/তিন ইঞ্চি শাড়ির পাড়/গামছা দিয়ে হালকা করে বাধঁতে হবে, যাতে হৎপিন্ডের দিকে রক্তের প্রবাহের গতি কমে যায়;\n\n" +
                "৪. বাঁধন যেন কোন অবস্থাতেই খুব বেশী শক্ত না হয়, সেদিকে লক্ষ্য রাখতে হবে। বাধঁনে নাইলনের মিহি বা চিকন সূতা/দড়ি ব্যবহার করা যাবে না;\n\n" +
                "৫. রোগীকে কোন ভাবেই হাঁটাচলা করতে দেওয়া যাবে না;\n" +
                "৬.রোগীকে যথাসম্ভব স্থির অবস্থায় বসিয়ে রাখতে হবে;\n" +
                "৭. শরীরের যে অংশে সাপ কেটেছে তা বুকের অবস্থান থেকে যথেষ্ট নিচে রাখতে হবে;\n" +
                "৮. সাপে কাটলে তাৎক্ষণিকভাবে শরীরের আংটি, চুরি, ব্রেসলেট, ঘড়ি খুলে ফেলতে হবে;\n" +
                "৯. ওঝা বা বেদের মাধ্যমে অবৈজ্ঞানিক উপায়ে চিকিৎসা করিয়ে সময় নষ্ট করা যাবে না;\n" +
                "১০. রোগীকে অবশ্যই যানবাহন যোগে হাসপাতালে নেয়া উচিত এবং সবসময় রোগীকে যানবাহনের মাঝখানে বসিয়ে নিতে হবে।\n");
        hashMap.put("resource", "সর্প দংশনে সচেতনতা অ্যাপ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title", "সর্প দংশনের প্রচলিত অপচিকিৎসা");
        hashMap.put("detail", "১. রোগীকে ওঝা/কবিরাজ/বেদে সম্প্রদায়ের কাছে চিকিৎসার জন্য নিয়ে যাওয়া ও সময় নষ্ট করা;\n" +
                "২. দংশিত স্থানে ধারালো ব্লেড বা ছুরি দিয়ে কেটে রক্ত বের করা;\n" +
                "৩. মুখ দিয়ে চুষে দংশিত স্থান থেকে রক্ত বের করা;\n" +
                "৪. তেল, ঘি, মরিচ, গোবর ইত্যাদি খাইয়ে রোগীকে বমি করানোর জন্য চেষ্টা করা;\n" +
                "৫. রোগীকে কেঁচো/কেঁচোর রস খাওয়ানোর চেষ্টা করা;\n" +
                "৬. গাছ-গাছড়ার রস দিয়ে প্রলেপ দেয়া ও কাঁচা ডিম, কফি, গোবর, তেঁতুল জাতীয় বিভিন্ন টক খাবার খাওয়ানো;\n" +
                "৭. একাধিক স্থানে নাইলনের রশি দিয়ে খুব শক্ত করে বাঁধন দেয়া;\n" +
                "৮. কাকিল মাছের ঠোঁট ও বেল গাছের কাঁটা দিয়ে সর্পদংশনের স্থান ছিদ্র করে রক্ত বের করার চেষ্টা করা;\n" +
                "৯. এসিড জাতীয় রাসায়নিক দ্রব্য দিয়ে সর্পদংশনের স্থান পুড়িয়ে দেয়৷ ও মরিচের গুঁড়া লাগানো;\n" +
                "১০. রোগীর দংশিত স্থানে চুন ও শিমের বিচি লাগানো;\n" +
                "১১. রাসেল'স ভাইপার, গ্রিন পিট ভাইপার দংশন হলে আক্রান্ত স্থান ফুলে গেলে ছিদ্র করে রক্ত বের করার চেষ্টা করা;\n" +
                "১২. সাপ হত্যা না করলে রোগী সুস্থ হবে না-এই মতবাদে সাপ ধরতে উদ্বুদ্ধ হওয়া;\n" +
                "১৩. কড়ি বা বাটি চালান দিয়ে দংশিত সাপকে আনার অপচেষ্টা করা ইত্যাদি।\n");
        hashMap.put("resource", "সর্প দংশনে সচেতনতা অ্যাপ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title", "সাপ সম্পর্কিত প্রচলিত কুসংস্কার");
        hashMap.put("detail", "■ সাপের মাথায় মণি থাকে;\n" +
                "■ বীণ বাজালে সাপ আসে ও নাচে;\n " +
                "■ সাপ গরুর দুধ খায়;\n" +
                "■ ফুলের গন্ধে সাপ আসে;\n" +
                "■ সাপ উড়তে পারে;\n" +
                "■ কড়ি চালান দিয়ে দংশিত সাপ আনা যায়; দাঁড়াশ সাপ মারাত্মক বিষধর- এটি লেজ দিয়ে আঘাত করলে স্থানটি পঁচে যায়;\n" +
                "■ সাপ মানুষকে চিনে রাখে, দিনের বেলায় আঘাত করলে রাতে ঘরে এসে কামড় দেয়;\n" +
                "■ কার্বলিক এসিড এবং মন্ত্রতন্ত্রতে সাপ নিয়ন্ত্রন করা যায়;\n" +
                "■ দুমুখো সাপ আছে;\n" +
                "■ মাইট্যা বা মেটে সাপ দংশনের পরে গোবরে পা পড়লে মৃত্যু নিশ্চিত;\n" +
                "■ শনি-মঙ্গলবার বিষহীন সাপের বিষ হয়;\n" +
                "■ সাপের পা দেখলে, ধনী হয়ে যাবে;\n" +
                "■ যে কোন সাপ দংশন করলে ওঝা ভালো করতে পারে ইত্যাদি।\n");
        hashMap.put("resource", "সর্প দংশনে সচেতনতা অ্যাপ");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title", "পরিবেশে সাপের গুরুত্ব");
        hashMap.put("detail", "■ সাপ আমাদের পরিবেশের ভারসাম্য রক্ষায় গুরুত্বপূর্ণ ভূমিকা পালন করে;\n" +
                "■ একটি প্রাপ্ত বয়স্ক দাঁড়াশ সাপ বছরে ৮০-১০০ টি ইঁদুর খেয়ে থাকে এবং কৃষকের বন্ধু হিসেবে কাজ করে;\n" +
                "■ মানুষের জীবন রক্ষায় বিষধর সাপের দংশনের প্রতিষেধক হিসেবে অ্যান্টিভেনম তৈরীতে বিষধর সাপের বিষ ব্যবহৃত হয়;\n" +
                "■ এছাড়াও সাপের বিষ জীবন রক্ষাকারী ঔষধ তৈরীর কাঁচামাল হিসেবে ব্যবহৃত হয়।\n" );
        hashMap.put("resource", "সর্প দংশনে সচেতনতা অ্যাপ");
        arrayList.add(hashMap);

    }
    //========================= hashmap data created for recyclerview ENDS here ================================



    //=============== Adapter Class created for recyclerview STARTS here================================
    private class myAdapter extends RecyclerView.Adapter<myAdapter.myViewholder> {

        private SparseBooleanArray expandedPositions = new SparseBooleanArray();
        private int expandedPosition = RecyclerView.NO_POSITION;
        private class myViewholder extends RecyclerView.ViewHolder {
            //item view er variable nibo eikhane
            LinearLayout motherLayout, discLayout;
            RelativeLayout itemClicked;
            ImageView arrowImg;
            TextView question, answer, resource;

            public myViewholder(@NonNull View itemView) {
                super(itemView);

                motherLayout = itemView.findViewById(R.id.motherLayout);
                itemClicked = itemView.findViewById(R.id.itemClicked);
                arrowImg = itemView.findViewById(R.id.arrowImg);
                discLayout = itemView.findViewById(R.id.discLayout);
                question = itemView.findViewById(R.id.question);
                answer = itemView.findViewById(R.id.answer);
                resource = itemView.findViewById(R.id.author);

            }
        }

        @NonNull
        @Override
        public myAdapter.myViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            //item view nibo eikhane,, item view er layout inflate korbo
            LayoutInflater inflater = getLayoutInflater();
            View myView = inflater.inflate(R.layout.qnaitems, parent, false);
            return new myAdapter.myViewholder(myView);
        }

        @Override
        public void onBindViewHolder(@NonNull myAdapter.myViewholder holder, int position) {

            //hashmap theke ene item view e data set korbo,,
            HashMap<String, String> hashMap = arrayList.get(position);
            String question = (String) hashMap.get("title");
            String answer = (String) hashMap.get("detail");
            String resource = (String) hashMap.get("resource");


            holder.question.setText(question);
            holder.answer.setText(answer);
            holder.resource.setText(resource);


            boolean isExpanded = expandedPosition == position;

            boolean isDarkMode = (getActivity().getResources().getConfiguration().uiMode
                    & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;

            holder.discLayout.setVisibility(isExpanded ? View.VISIBLE : View.GONE);

            if (isDarkMode) {
                holder.motherLayout.setBackgroundColor(isExpanded ? Color.parseColor("#95166A16") : Color.parseColor("#424242"));
            }else {
                holder.motherLayout.setBackgroundColor(isExpanded ? Color.parseColor("#D8C2FFC5") : Color.parseColor("#FFFFF0"));
            }

            holder.arrowImg.setImageResource(isExpanded ? R.drawable.uparrow : R.drawable.downarrow);

            // Handle click listener to expand/collapse the item
            holder.itemClicked.setOnClickListener(v -> {
                boolean currentlyExpanded = expandedPositions.get(position, false);
                int previousExpandedPosition = expandedPosition;

                // Set the new expanded position (collapse if clicking the same item)
                expandedPosition = isExpanded ? RecyclerView.NO_POSITION : position;

                // Notify changes to collapse the previous item and expand the new one
                notifyItemChanged(previousExpandedPosition);
                notifyItemChanged(expandedPosition);
            });

            //item er animation control
            holder.itemView.setAnimation(null);
        }

        @Override
        public int getItemCount() {
            return arrayList.size();
        }
    }
    //=============== Adapter Class for recyclerview ENDS here ================================


}