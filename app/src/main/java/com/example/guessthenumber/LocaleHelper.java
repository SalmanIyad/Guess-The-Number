package com.example.guessthenumber;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;

import java.util.Locale;

public class LocaleHelper {

     // helper: to set langauge based on SharedPreferences

    public static void setLocale(Context context) {

        // read the language prefrence,  default to EN

        SharedPreferences prefs = context.getSharedPreferences("GamePrefs", Context.MODE_PRIVATE);
       
        String language= prefs.getString("AppLang", "en");

        updateResources(context, language);

    }

     // update conf to new Locale

    private static void updateResources(Context context, String language) {

        Locale locale = new Locale(language);
        Locale.setDefault(locale);

        Resources resources=context.getResources();
        Configuration configuration =resources.getConfiguration();
        configuration.setLocale(locale);

        resources.updateConfiguration(configuration,resources.getDisplayMetrics());
   
    }
}
