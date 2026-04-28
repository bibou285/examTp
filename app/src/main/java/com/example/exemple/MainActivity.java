package com.example.exemple;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText noun ;
    EditText password ;
    Button btnent ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       setContentView(R.layout.activity_main);

       noun = findViewById(R.id.nom);
       password =findViewById(R.id.motdepasse);
       btnent = findViewById(R.id.btnlogin);
       EditText edtNom = findViewById(R.id.nom);
       EditText edtPass = findViewById(R.id.motdepasse);

        btnent  .setOnClickListener(v -> {
            String user = edtNom.getText().toString().trim();
            String pass = edtPass.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            } else {

                if (user.equals("admin") && pass.equals("admin")) {
                    startActivity(new Intent(this, Activity2.class));
                } else {
                    Toast.makeText(this, "Incorrect name or password  ", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "Interface 2");
        menu.add(0, 2, 0, "Interface 3");
        menu.add(0, 3, 0, "Quitter");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case 1:
                startActivity(new Intent(this, Activity2.class));
                return true;
            case 2:
                startActivity(new Intent(this, Activity3.class));
                return true;
            case 3:
                finish();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}



