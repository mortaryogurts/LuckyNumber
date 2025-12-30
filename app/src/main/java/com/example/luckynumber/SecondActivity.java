package com.example.luckynumber;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class SecondActivity extends AppCompatActivity {
    TextView welcomeTxt;
    TextView luckyNumber;
    Button shareNumber;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        welcomeTxt = findViewById(R.id.luckyNumberis);
        luckyNumber = findViewById(R.id.numberLucky);
        shareNumber = findViewById(R.id.shareLuckyNumber);

        Intent i = getIntent();
        String userName = i.getStringExtra("name");

        int randomNum = generateNumber();
        luckyNumber.setText(""+randomNum);

        shareNumber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareData(userName, randomNum);
            }
        });
    }
    public int generateNumber(){
        Random random = new Random();
        int upperLimit = 1000;
        return random.nextInt(upperLimit);
    }
    public void shareData(String userName, int randomNum){
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        //Additional Info
        i.putExtra(Intent.EXTRA_SUBJECT,userName+"got lucky today!");
        i.putExtra(Intent.EXTRA_TEXT, "Their Lucky Number is: " + randomNum);
        //shows the list of applications that can share this information.
        //for the user to decide which application to share it with.
        startActivity(Intent.createChooser(i, "Choose a Platform"));
    }
}