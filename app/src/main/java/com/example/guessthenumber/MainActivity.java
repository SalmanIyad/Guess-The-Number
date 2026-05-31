package com.example.guessthenumber;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {



    private RadioGroup lang_group;
    private RadioGroup diff_group;
    private Button start_btn;



    @Override
    protected void onCreate(Bundle savedInstanceState) {


        // read the language prefrence and apply the locale BEFORE loading the layout
        LocaleHelper.setLocale(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lang_group = findViewById(R.id.lang_group);
        diff_group = findViewById(R.id.diff_group);
        start_btn = findViewById(R.id.start_btn);



        loadPreferences();


         // Listen for language changes 
        lang_group.setOnCheckedChangeListener((group, checkedId) -> {
            savePreferences();
            recreate();
        });

         // Listen for difficulty changes 
        diff_group.setOnCheckedChangeListener((group, checkedId) -> {
            savePreferences();
            // recreate();
        });


        start_btn.setOnClickListener(v -> {

            // savePreferences();
            
            // start game activity
            Intent intent = new Intent(MainActivity.this, GameActivity.class);
            startActivity(intent);

        });

    }


    private void loadPreferences() {

         // Init SharedPreferences
        SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);
        
        String savLang = prefs.getString("AppLang", "en");
        if (savLang.equals("ar")) lang_group.check(R.id.rbArabic);
        else lang_group.check(R.id.rbEnglish);


        String savDiff = prefs.getString("GameLevel", "easy");

        if (savDiff.equals("hard")) diff_group.check(R.id.rbHard);

        else if (savDiff.equals("medium")) diff_group.check(R.id.rbMedium);

        else diff_group.check(R.id.rbEasy);

    }

    private void savePreferences() {

         // open the Shared Preferences editor

        SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();


        // Save selected langauge

        int sLangId = lang_group.getCheckedRadioButtonId();

        if (sLangId == R.id.rbArabic) editor.putString("AppLang", "ar");

        else editor.putString("AppLang", "en");



        // Save selected diffculty

        int sDiffId = diff_group.getCheckedRadioButtonId();

        if (sDiffId == R.id.rbHard) editor.putString("GameLevel", "hard");

        else if (sDiffId == R.id.rbMedium) editor.putString("GameLevel", "medium");
       
        else editor.putString("GameLevel", "easy");


        //  apply changes
        
        editor.apply();
        editor.commit();

        //  confirmation Toast
        Toast.makeText(MainActivity.this, R.string.settings_saved, Toast.LENGTH_SHORT).show();
            
    }
}