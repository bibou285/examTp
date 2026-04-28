package com.example.exemple;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;

import com.example.exemple.Activity2;
import com.example.exemple.MainActivity;

public class Activity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_3);
    }

    // ========== OPTIONS MENU ==========
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "Login");
        menu.add(0, 2, 0, "Interface 2");
        menu.add(0, 3, 0, "Quitter");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case 1:
                startActivity(new Intent(this, MainActivity.class));
                return true;
            case 2:
                startActivity(new Intent(this, Activity2.class));
                return true;
            case 3:
                finish();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}