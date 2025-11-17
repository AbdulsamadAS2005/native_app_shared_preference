package com.example.ass_2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    private TextView textViewUsername, textViewEmail, textViewTheme, textViewNotifications;
    private SharedPrefManager sharedPrefManager;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        initializeViews(view);
        displayUserPreferences();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        displayUserPreferences();
    }

    private void initializeViews(View view) {
        sharedPrefManager = SharedPrefManager.getInstance(requireContext());

        textViewUsername = view.findViewById(R.id.textViewUsername);
        textViewEmail = view.findViewById(R.id.textViewEmail);
        textViewTheme = view.findViewById(R.id.textViewTheme);
        textViewNotifications = view.findViewById(R.id.textViewNotifications);
    }

    private void displayUserPreferences() {
        textViewUsername.setText(sharedPrefManager.getUsername());
        textViewEmail.setText(sharedPrefManager.getEmail());
        textViewTheme.setText(sharedPrefManager.getThemeColor());

        String notificationsStatus = sharedPrefManager.getNotifications() ? "Enabled" : "Disabled";
        textViewNotifications.setText(notificationsStatus);
    }
}