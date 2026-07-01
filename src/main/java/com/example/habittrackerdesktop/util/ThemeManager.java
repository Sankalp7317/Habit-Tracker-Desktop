package com.example.habittrackerdesktop.util;

import javafx.scene.Scene;

import java.util.prefs.Preferences;

public final class ThemeManager {

    private static final Preferences prefs =
            Preferences.userRoot().node("HabitTracker");

    private static final String THEME_KEY = "theme";

    private ThemeManager() {
    }

    public static void applyTheme(Scene scene) {

        scene.getStylesheets().clear();

        scene.getStylesheets().add(
                ThemeManager.class
                        .getResource("/css/style.css")
                        .toExternalForm()
        );

        String theme = prefs.get(THEME_KEY, "light");

        scene.getStylesheets().add(
                ThemeManager.class
                        .getResource("/css/" + theme + ".css")
                        .toExternalForm()
        );

    }

    public static void setTheme(Scene scene, String theme) {

        prefs.put(THEME_KEY, theme);

        applyTheme(scene);

    }

    public static String getTheme() {

        return prefs.get(THEME_KEY, "light");

    }

}