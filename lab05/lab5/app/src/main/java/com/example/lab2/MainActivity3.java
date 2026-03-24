package com.example.lab2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.view.View;
import android.os.Bundle;

public class MainActivity3 extends AppCompatActivity {
    @Override
    protected void onStart() {
        super.onStart();
        overridePendingTransition(R.anim.question_in,R.anim.question_out);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

    }
    public void changeToStart(View view){
        Intent intent = new Intent();
        intent.setClass(MainActivity3.this,MainActivity.class);
        startActivity(intent);
    }
    public void changeToIdeal(View view){
        Intent intent = new Intent();
        intent.setClass(MainActivity3.this,MainActivity2.class);
        startActivity(intent);
    }
    public void endthesystem(View view){
        Intent startMain = new Intent(Intent.ACTION_MAIN); startMain.addCategory(Intent.CATEGORY_HOME);
        startMain.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK); startActivity(startMain); System.exit(0);
    }

}