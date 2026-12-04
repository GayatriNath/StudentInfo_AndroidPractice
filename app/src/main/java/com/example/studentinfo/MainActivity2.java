package com.example.studentinfo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity implements View

        .OnClickListener{
    Button button;
   TextView t1,t2,t3;
    String s1,s2,s3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main2);

        button=findViewById(R.id.button);
        t1=findViewById(R.id.dname);
        t2=findViewById(R.id.dclass);
        t3 = findViewById(R.id.droll);

        //receiving the data from activity 1
        try {
            Intent extras = getIntent();
            s1 = extras.getStringExtra("name");
            t1.setText(s1);
            s2 = extras.getStringExtra("class");
            t2.setText(s2);
            s3 = extras.getStringExtra("roll");
            t3.setText(s3);
        }catch (Exception e){
            t1.setText("Not able to get data");
            t2.setText("Not able to get data");
            t3.setText("Not able to get data");
        }
        button.setOnClickListener(this);



    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if(id == R.id.button) {
            Intent i = new Intent(MainActivity2.this, MainActivity.class);
            startActivity(i);
        }


    }
}