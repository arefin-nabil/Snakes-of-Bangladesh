package com.binarybardbd.snakesofbangladesh.homefragments;

import android.content.Intent;
import android.os.Bundle;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.listfragments.SearchFragmentActivity;

public class QnaFragment extends Fragment {
    AppCompatButton seemorebtn;
    CardView cardView1, cardView2, cardView3, cardView4;
    ImageView arrowImg1, arrowImg2, arrowImg3, arrowImg4;
    LinearLayout motherLayout1, motherLayout2, motherLayout3, motherLayout4, discLayout1, discLayout2, discLayout3, discLayout4;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_qna, container, false);

        seemorebtn = view.findViewById(R.id.seemorebtn);
        cardView1 = view.findViewById(R.id.cardView1);
        cardView2 = view.findViewById(R.id.cardView2);
        cardView3 = view.findViewById(R.id.cardView3);
        cardView4 = view.findViewById(R.id.cardView4);
        arrowImg1 = view.findViewById(R.id.arrowImg1);
        arrowImg2 = view.findViewById(R.id.arrowImg2);
        arrowImg3 = view.findViewById(R.id.arrowImg3);
        arrowImg4 = view.findViewById(R.id.arrowImg4);
        motherLayout1 = view.findViewById(R.id.motherLayout1);
        motherLayout2 = view.findViewById(R.id.motherLayout2);
        motherLayout3 = view.findViewById(R.id.motherLayout3);
        motherLayout4 = view.findViewById(R.id.motherLayout4);
        discLayout1 = view.findViewById(R.id.discLayout1);
        discLayout2 = view.findViewById(R.id.discLayout2);
        discLayout3 = view.findViewById(R.id.discLayout3);
        discLayout4 = view.findViewById(R.id.discLayout4);

        //================= See more button ============================
        seemorebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), SearchFragmentActivity.class);
                intent.putExtra("load_fragment", "QnaListFragment");
                startActivity(intent);
                requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });
        //================= See more button ============================

        cardView1.setOnClickListener(View -> {
                if (discLayout1.getVisibility() == View.GONE){
                    TransitionManager.beginDelayedTransition(motherLayout1, new AutoTransition());
                    discLayout1.setVisibility(View.VISIBLE);
                    arrowImg1.setImageResource(R.drawable.uparrow);
                    discLayout2.setVisibility(View.GONE);
                    discLayout3.setVisibility(View.GONE);
                    discLayout4.setVisibility(View.GONE);

                } else {
                    TransitionManager.beginDelayedTransition(motherLayout1, new AutoTransition());
                    discLayout1.setVisibility(View.GONE);
                    arrowImg1.setImageResource(R.drawable.downarrow);
                    discLayout2.setVisibility(View.GONE);
                    discLayout3.setVisibility(View.GONE);
                    discLayout4.setVisibility(View.GONE);
                }
        });
        cardView2.setOnClickListener(View -> {
            if (discLayout2.getVisibility() == View.GONE){
                TransitionManager.beginDelayedTransition(motherLayout2, new AutoTransition());
                discLayout2.setVisibility(View.VISIBLE);
                arrowImg2.setImageResource(R.drawable.uparrow);
                discLayout1.setVisibility(View.GONE);
                discLayout3.setVisibility(View.GONE);
                discLayout4.setVisibility(View.GONE);
            } else {
                TransitionManager.beginDelayedTransition(motherLayout2, new AutoTransition());
                discLayout2.setVisibility(View.GONE);
                arrowImg2.setImageResource(R.drawable.downarrow);
                discLayout1.setVisibility(View.GONE);
                discLayout3.setVisibility(View.GONE);
                discLayout4.setVisibility(View.GONE);
            }
        });
        cardView3.setOnClickListener(View -> {
            if (discLayout3.getVisibility() == View.GONE){
                TransitionManager.beginDelayedTransition(motherLayout3, new AutoTransition());
                discLayout3.setVisibility(View.VISIBLE);
                arrowImg3.setImageResource(R.drawable.uparrow);
                discLayout1.setVisibility(View.GONE);
                discLayout2.setVisibility(View.GONE);
                discLayout4.setVisibility(View.GONE);
            } else {
                TransitionManager.beginDelayedTransition(motherLayout3, new AutoTransition());
                discLayout3.setVisibility(View.GONE);
                arrowImg3.setImageResource(R.drawable.downarrow);
                discLayout1.setVisibility(View.GONE);
                discLayout2.setVisibility(View.GONE);
                discLayout4.setVisibility(View.GONE);
            }
        });
        cardView4.setOnClickListener(View -> {
            if (discLayout4.getVisibility() == View.GONE){
                TransitionManager.beginDelayedTransition(motherLayout4, new AutoTransition());
                discLayout4.setVisibility(View.VISIBLE);
                arrowImg4.setImageResource(R.drawable.uparrow);
                discLayout1.setVisibility(View.GONE);
                discLayout2.setVisibility(View.GONE);
                discLayout3.setVisibility(View.GONE);
            } else {
                TransitionManager.beginDelayedTransition(motherLayout4, new AutoTransition());
                discLayout4.setVisibility(View.GONE);
                arrowImg4.setImageResource(R.drawable.downarrow);
                discLayout1.setVisibility(View.GONE);
                discLayout2.setVisibility(View.GONE);
                discLayout3.setVisibility(View.GONE);
            }
        });

        return view;
    }

}