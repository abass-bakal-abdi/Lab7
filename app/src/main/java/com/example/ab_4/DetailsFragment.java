package com.example.ab_4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DetailsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_details, container, false);

        TextView nameView = view.findViewById(R.id.value_name);
        TextView heightView = view.findViewById(R.id.value_height);
        TextView massView = view.findViewById(R.id.value_mass);

        if (getArguments() != null) {
            Character character = (Character) getArguments().getSerializable("character");
            nameView.setText(character.getName());
            heightView.setText(character.getHeight());
            massView.setText(character.getMass());
        }

        return view;
    }
}
