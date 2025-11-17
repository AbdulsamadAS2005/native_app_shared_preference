package com.example.ass_2;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPrefManager {
    private static final String PREF_NAME = "UserPreferences";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_THEME_COLOR = "theme_color";
    private static final String KEY_NOTIFICATIONS = "notifications";

    private static SharedPrefManager instance;
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    private SharedPrefManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public static synchronized SharedPrefManager getInstance(Context context) {
        if (instance == null) {
            instance = new SharedPrefManager(context);
        }
        return instance;
    }

    // Save user data
    public void saveUserData(String username, String email, String themeColor, boolean notifications) {
        editor.putString(KEY_USERNAME, username);
        editor.putString(KEY_EMAIL, email);
        editor.putString(KEY_THEME_COLOR, themeColor);
        editor.putBoolean(KEY_NOTIFICATIONS, notifications);
        editor.apply();
    }

    // Get individual values
    public String getUsername() {
        return sharedPreferences.getString(KEY_USERNAME, "Not set");
    }

    public String getEmail() {
        return sharedPreferences.getString(KEY_EMAIL, "Not set");
    }

    public String getThemeColor() {
        return sharedPreferences.getString(KEY_THEME_COLOR, "Light");
    }

    public boolean getNotifications() {
        return sharedPreferences.getBoolean(KEY_NOTIFICATIONS, true);
    }

    // Check if user data exists
    public boolean hasUserData() {
        return sharedPreferences.contains(KEY_USERNAME);
    }

    // Clear all preferences
    public void clearPreferences() {
        editor.clear();
        editor.apply();
    }
}