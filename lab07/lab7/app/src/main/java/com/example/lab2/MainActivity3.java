package com.example.lab2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.view.View;
import android.os.Bundle;

public class MainActivity3 extends AppCompatActivity {
    public int height,age,leg1,act,contiune1;
    public double weight;
    public String leg,Weight1,Weight2,caleach;


    @Override
    protected void onStart() {
        super.onStart();
        overridePendingTransition(R.anim.question_in,R.anim.question_out);
        try {
            Bundle bundle0311 = this.getIntent().getExtras();
            leg = bundle0311.getString("Name");
            Weight1 = bundle0311.getString("Weightrange1");
            Weight2 = bundle0311.getString("Weightrange2");
            caleach = bundle0311.getString("caleachday1");
            weight = bundle0311.getDouble("weight");
            height = bundle0311.getInt("height");
            age = bundle0311.getInt("age");
            leg1 = bundle0311.getInt("leg");
            act = bundle0311.getInt("act");
            contiune1 = bundle0311.getInt("contiune");
        }
        catch(Exception e){

        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

    }
    public void changeToStart(View view){
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        try{
            bundle.putDouble("weight",weight);
            bundle.putInt("height",height);
            bundle.putInt("age",age);
            bundle.putInt("leg",leg1);
            bundle.putInt("act",act);
            bundle.putInt("contiune",contiune1);
            intent.putExtras(bundle);
        }
        catch(Exception e){

        }
        intent.setClass(MainActivity3.this,MainActivity.class);
        startActivity(intent);
    }
    public void changeToIdeal(View view){
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        try{
            bundle.putDouble("weight",weight);
            bundle.putInt("height",height);
            bundle.putInt("age",age);
            bundle.putInt("leg",leg1);
            bundle.putInt("act",act);
            bundle.putInt("contiune",contiune1);
            intent.putExtras(bundle);
        }
        catch(Exception e){

        }
        intent.setClass(MainActivity3.this,MainActivity2.class);
        startActivity(intent);
    }
    public void endthesystem(View view){
        Intent startMain = new Intent(Intent.ACTION_MAIN); startMain.addCategory(Intent.CATEGORY_HOME);
        startMain.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK); startActivity(startMain); System.exit(0);
    }

}