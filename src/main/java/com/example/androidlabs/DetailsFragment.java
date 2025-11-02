package com.example.androidlabs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DetailsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_details, container, false);

        Bundle b = getArguments();
        if (b != null) {
            ((TextView) v.findViewById(R.id.tvName)).setText(b.getString("name", ""));
            ((TextView) v.findViewById(R.id.tvHeight)).setText(b.getString("height", ""));
            ((TextView) v.findViewById(R.id.tvMass)).setText(b.getString("mass", ""));
            ((TextView) v.findViewById(R.id.tvGender)).setText(b.getString("gender", ""));
            ((TextView) v.findViewById(R.id.tvBirthYear)).setText(b.getString("birth_year", ""));
        }
        return v;
    }
}
package com.example.androidlabs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DetailsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_details, container, false);

        Bundle b = getArguments();
        if (b != null) {
            ((TextView) v.findViewById(R.id.tvName)).setText(b.getString("name", ""));
            ((TextView) v.findViewById(R.id.tvHeight)).setText(b.getString("height", ""));
            ((TextView) v.findViewById(R.id.tvMass)).setText(b.getString("mass", ""));
            ((TextView) v.findViewById(R.id.tvGender)).setText(b.getString("gender", ""));
            ((TextView) v.findViewById(R.id.tvBirthYear)).setText(b.getString("birth_year", ""));
        }
        return v;
    }
}
