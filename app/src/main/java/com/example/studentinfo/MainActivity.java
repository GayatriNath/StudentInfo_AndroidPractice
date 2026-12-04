package com.example.studentinfo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View

        .OnClickListener {
    EditText e1,e2,e3;
    Button b1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        e1 =findViewById(R.id.name);
        e2 =findViewById(R.id.cl);
        e3=findViewById(R.id.roll);
        b1=findViewById(R.id.btn);

        e1.setOnClickListener(this);
        e2.setOnClickListener(this);
        e3.setOnClickListener(this);
        b1.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if(id == R.id.btn){
                Intent myintent = new Intent(MainActivity.this,MainActivity2.class);
                myintent.putExtra("name",e1.getText().toString());
                myintent.putExtra("class",e2.getText().toString());
                myintent.putExtra("roll",e3.getText().toString());
                startActivity(myintent);

        }


    }
}