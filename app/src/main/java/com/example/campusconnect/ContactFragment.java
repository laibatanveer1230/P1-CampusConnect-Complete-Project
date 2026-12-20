
package com.example.campusconnect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ContactFragment extends Fragment {

    private Button btnCall;
    private Button btnWebsite;

    public ContactFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_contact,
                container,
                false
        );

        btnCall = view.findViewById(R.id.btn_contact_call);
        btnWebsite = view.findViewById(R.id.btn_contact_website);

        btnCall.setOnClickListener(v -> {

            String phone = getString(R.string.college_phone);

            Intent intent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + phone)
            );

            startActivity(intent);
        });

        btnWebsite.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://example.com")
            );

            startActivity(intent);
        });

        return view;
    }
}
