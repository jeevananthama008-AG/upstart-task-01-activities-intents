
package com.example.activitiesintents;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        String name = getIntent().getStringExtra("NAME");
        String department = getIntent().getStringExtra("DEPT");

        TextView result = findViewById(R.id.result);

        result.setText("Student Details\n\nName: " + name
                + "\nDepartment: " + department);
    }
}
