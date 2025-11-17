package com.example.ass_2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

public class SettingsFragment extends Fragment {

    private EditText editTextUsername, editTextEmail;
    private RadioGroup radioGroupTheme;
    private CheckBox checkBoxNotifications;
    private Button buttonSave, buttonReset;
    private SharedPrefManager sharedPrefManager;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        initializeViews(view);
        setupClickListeners();
        loadExistingPreferences();

        return view;
    }

    private void initializeViews(View view) {
        sharedPrefManager = SharedPrefManager.getInstance(requireContext());

        editTextUsername = view.findViewById(R.id.editTextUsername);
        editTextEmail = view.findViewById(R.id.editTextEmail);
        radioGroupTheme = view.findViewById(R.id.radioGroupTheme);
        checkBoxNotifications = view.findViewById(R.id.checkBoxNotifications);
        buttonSave = view.findViewById(R.id.buttonSave);
        buttonReset = view.findViewById(R.id.buttonReset);
    }

    private void setupClickListeners() {
        buttonSave.setOnClickListener(v -> savePreferences());
        buttonReset.setOnClickListener(v -> resetPreferences());
    }

    private void loadExistingPreferences() {
        if (sharedPrefManager.hasUserData()) {
            editTextUsername.setText(sharedPrefManager.getUsername());
            editTextEmail.setText(sharedPrefManager.getEmail());
            checkBoxNotifications.setChecked(sharedPrefManager.getNotifications());

            // Set theme radio button
            String theme = sharedPrefManager.getThemeColor();
            if (theme.equals("Dark")) {
                radioGroupTheme.check(R.id.radioDark);
            } else {
                radioGroupTheme.check(R.id.radioLight);
            }
        }
    }

    private void savePreferences() {
        String username = editTextUsername.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();

        if (!validateInput(username, email)) {
            return;
        }

        String themeColor = getSelectedTheme();
        boolean notifications = checkBoxNotifications.isChecked();

        sharedPrefManager.saveUserData(username, email, themeColor, notifications);

        Toast.makeText(getContext(), "Preferences saved successfully!", Toast.LENGTH_SHORT).show();
    }

    private boolean validateInput(String username, String email) {
        if (username.isEmpty()) {
            editTextUsername.setError("Username is required");
            editTextUsername.requestFocus();
            return false;
        }

        if (email.isEmpty()) {
            editTextEmail.setError("Email is required");
            editTextEmail.requestFocus();
            return false;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextEmail.setError("Enter a valid email address");
            editTextEmail.requestFocus();
            return false;
        }

        return true;
    }

    private String getSelectedTheme() {
        int selectedId = radioGroupTheme.getCheckedRadioButtonId();

        if (selectedId == R.id.radioDark) {
            return "Dark";
        } else {
            return "Light";
        }
    }

    private void resetPreferences() {
        sharedPrefManager.clearPreferences();
        clearForm();
        Toast.makeText(getContext(), "Preferences reset successfully!", Toast.LENGTH_SHORT).show();
    }

    private void clearForm() {
        editTextUsername.setText("");
        editTextEmail.setText("");
        radioGroupTheme.check(R.id.radioLight);
        checkBoxNotifications.setChecked(true);
    }
}