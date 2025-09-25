package com.example.fragmenu;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


public class exitFragment extends Fragment {


        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            View view = inflater.inflate(R.layout.fragment_exit, container, false);

            Button exitButton = view.findViewById(R.id.exit_button);
            exitButton.setOnClickListener(v -> {
                requireActivity().finishAffinity(); // يغلق التطبيق بالكامل
            });

            return view;
        }
    }

