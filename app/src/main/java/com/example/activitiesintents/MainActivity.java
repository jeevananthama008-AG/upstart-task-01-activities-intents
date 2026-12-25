package com.example.activitiesintents;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText name = findViewById(R.id.nameInput);
        EditText dept = findViewById(R.id.deptInput);
        Button send = findViewById(R.id.sendButton);

        send.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("NAME", name.getText().toString());
            intent.putExtra("DEPT", dept.getText().toString());
            startActivity(intent);
        });
    }
}
