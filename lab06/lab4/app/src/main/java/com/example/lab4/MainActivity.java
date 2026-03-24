package com.example.lab4;

import android.content.Intent;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.*;
import android.view.View;
import android.widget.*;


public class MainActivity extends AppCompatActivity {
    final Handler handler = new Handler();
    public Knight knight;
    TextView  b[] = new TextView[65];
    public Button restart;
    public int autoset=0;
    public TextView output,hitoutput,missoutput,scoreoutput;
    public int start_x,start_y;
    public double Score;
    public int p_x,p_y=0;
    public int hitnumber=0;
    public int missnumber=0;
    public int rednumber=1;
    public int leg=0;
    public int continue2=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        knight = new Knight();
        setContentView(R.layout.activity_main);
        b[1]= findViewById(R.id.textView);
        b[2]= findViewById(R.id.textView1);
        b[3]= findViewById(R.id.textView2);
        b[4]= findViewById(R.id.textView3);
        b[5]= findViewById(R.id.textView4);
        b[6]= findViewById(R.id.textView5);
        b[7]= findViewById(R.id.textView6);
        b[8]= findViewById(R.id.textView7);
        b[9]= findViewById(R.id.textView8);
        b[10]= findViewById(R.id.textView9);
        b[11]= findViewById(R.id.textView10);
        b[12]= findViewById(R.id.textView11);
        b[13]= findViewById(R.id.textView12);
        b[14]= findViewById(R.id.textView13);
        b[15]= findViewById(R.id.textView14);
        b[16]= findViewById(R.id.textView15);
        b[17]= findViewById(R.id.textView16);
        b[18]= findViewById(R.id.textView17);
        b[19]= findViewById(R.id.textView18);
        b[20]= findViewById(R.id.textView19);
        b[21]= findViewById(R.id.textView20);
        b[22]= findViewById(R.id.textView21);
        b[23]= findViewById(R.id.textView22);
        b[24]= findViewById(R.id.textView23);
        b[25]= findViewById(R.id.textView24);
        b[26]= findViewById(R.id.textView25);
        b[27]= findViewById(R.id.textView26);
        b[28]= findViewById(R.id.textView27);
        b[29]= findViewById(R.id.textView28);
        b[30]= findViewById(R.id.textView29);
        b[31]= findViewById(R.id.textView30);
        b[32]= findViewById(R.id.textView31);
        b[33]= findViewById(R.id.textView32);
        b[34]= findViewById(R.id.textView33);
        b[35]= findViewById(R.id.textView34);
        b[36]= findViewById(R.id.textView35);
        b[37]= findViewById(R.id.textView36);
        b[38]= findViewById(R.id.textView37);
        b[39]= findViewById(R.id.textView38);
        b[40]= findViewById(R.id.textView39);
        b[41]= findViewById(R.id.textView40);
        b[42]= findViewById(R.id.textView41);
        b[43]= findViewById(R.id.textView42);
        b[44]= findViewById(R.id.textView43);
        b[45]= findViewById(R.id.textView44);
        b[46]= findViewById(R.id.textView45);
        b[47]= findViewById(R.id.textView46);
        b[48]= findViewById(R.id.textView47);
        b[49]= findViewById(R.id.textView48);
        b[50]= findViewById(R.id.textView49);
        b[51]= findViewById(R.id.textView50);
        b[52]= findViewById(R.id.textView51);
        b[53]= findViewById(R.id.textView52);
        b[54]= findViewById(R.id.textView53);
        b[55]= findViewById(R.id.textView54);
        b[56]= findViewById(R.id.textView55);
        b[57]= findViewById(R.id.textView56);
        b[58]= findViewById(R.id.textView57);
        b[59]= findViewById(R.id.textView58);
        b[60]= findViewById(R.id.textView59);
        b[61]= findViewById(R.id.textView60);
        b[62]= findViewById(R.id.textView61);
        b[63]= findViewById(R.id.textView62);
        b[64]= findViewById(R.id.textView63);
        output = findViewById(R.id.textView65);

        restart = findViewById(R.id.button6);

        start_x= knight.position_X;
        start_y= knight.position_Y;
        hitoutput=findViewById(R.id.textView67);
        scoreoutput=findViewById(R.id.textView68);
        missoutput=findViewById(R.id.textView69);

        try{
       Bundle bundle0311 =this.getIntent().getExtras();
        leg = bundle0311.getInt("Name");
        scoreoutput.setText("答案"+leg);
        }catch (Exception e){
            scoreoutput.setText("Error");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        Bundle bundle0411 =this.getIntent().getExtras();
        try{
            continue2 = bundle0411.getInt("Continue");
        }catch (Exception e) {
            missoutput.setText("Error");
        }
        if(continue2==1){
            try{

                knight.check[0] = bundle0411.getIntArray("check0");
                knight.check[1] = bundle0411.getIntArray("check1");
                knight.check[2] = bundle0411.getIntArray("check2");
                knight.check[3] = bundle0411.getIntArray("check3");
                knight.check[4] = bundle0411.getIntArray("check4");
                knight.check[5] = bundle0411.getIntArray("check5");
                knight.check[6] = bundle0411.getIntArray("check6");
                knight.check[7] = bundle0411.getIntArray("check7");
                knight.check2[0] = bundle0411.getIntArray("check2_0");
                knight.check2[1] = bundle0411.getIntArray("check2_1");
                knight.check2[2] = bundle0411.getIntArray("check2_2");
                knight.check2[3] = bundle0411.getIntArray("check2_3");
                knight.check2[4] = bundle0411.getIntArray("check2_4");
                knight.check2[5] = bundle0411.getIntArray("check2_5");
                knight.check2[6] = bundle0411.getIntArray("check2_6");
                knight.check2[7] = bundle0411.getIntArray("check2_7");
                p_x = bundle0411.getInt("start_X");
                p_y = bundle0411.getInt("start_y");
                knight.position_X=p_x;
                knight.position_Y=p_y;
                hitnumber= bundle0411.getInt("Hitnumber");
                missnumber = bundle0411.getInt("Missnumber");
                rednumber = bundle0411.getInt("Rednumber");
                leg=bundle0411.getInt("Speed");
                Score=bundle0411.getDouble("Score");
                missoutput.setText("Miss: "+missnumber);
                hitoutput.setText("Hit: "+hitnumber);
                scoreoutput.setText("Score: "+Score);
            }catch(Exception e) {
                missoutput.setText("Error");
            }
        }
        try{
            autorunning();
        }catch(Exception e) {
            missoutput.setText("Error");
        }
    }

    public void checking(){
        for(int i=0;i<8;i++){
            for(int j=1;j<9;j++){
                if(knight.check[i][j-1]==1){
                    b[i*8+j].setBackgroundColor(android.graphics.Color.RED);
                    b[i*8+j].setText(" ");
                }
            }
        }
    }
    public void reset(){
        for(int j=0;j<8;j+=2){
            for(int i=1;i<9;i+=2){
                b[j*8+i].setBackgroundColor(android.graphics.Color.WHITE);
                b[j*8+i+1].setBackgroundColor(android.graphics.Color.BLUE);
            }
        }
        for(int j=1;j<8;j+=2){
            for(int i=1;i<9;i+=2){
                b[j*8+i].setBackgroundColor(android.graphics.Color.BLUE);
                b[j*8+i+1].setBackgroundColor(android.graphics.Color.WHITE);
            }
        }
    }
    public void hit7(View view){
        if(((p_x) * 8 + p_y + 1)==7){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit8(View view){
        if(((p_x) * 8 + p_y + 1)==8){
            if(knight.check2[p_x][p_y]==0) {
                hitnumber++;
                hitoutput.setText("Hit:" + p_x + "," + p_y + "," + hitnumber);
                knight.check2[p_x][p_y] = 1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit9(View view){
        if(((p_x) * 8 + p_y + 1)==9){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit10(View view){
        if(((p_x) * 8 + p_y + 1)==10){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit11(View view){
        if(((p_x) * 8 + p_y + 1)==11){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit12(View view){
        if(((p_x) * 8 + p_y + 1)==12){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit13(View view){
        if(((p_x) * 8 + p_y + 1)==13){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit14(View view){
        if(((p_x) * 8 + p_y + 1)==14){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit15(View view){
        if(((p_x) * 8 + p_y + 1)==15){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit16(View view){
        if(((p_x) * 8 + p_y + 1)==16){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit17(View view){
        if(((p_x) * 8 + p_y + 1)==17){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit18(View view){
        if(((p_x) * 8 + p_y + 1)==18){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit19(View view){
        if(((p_x) * 8 + p_y + 1)==19){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit20(View view){
        if(((p_x) * 8 + p_y + 1)==20){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit21(View view){
        if(((p_x) * 8 + p_y + 1)==21){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit22(View view){
        if(((p_x) * 8 + p_y + 1)==22){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit23(View view){
        if(((p_x) * 8 + p_y + 1)==23){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit24(View view){
        if(((p_x) * 8 + p_y + 1)==24){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit25(View view){
        if(((p_x) * 8 + p_y + 1)==25){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit26(View view){
        if(((p_x) * 8 + p_y + 1)==26){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit27(View view){
        if(((p_x) * 8 + p_y + 1)==27){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit28(View view){
        if(((p_x) * 8 + p_y + 1)==28){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit29(View view){
        if(((p_x) * 8 + p_y + 1)==29){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit30(View view){
        if(((p_x) * 8 + p_y + 1)==30){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit31(View view){
        if(((p_x) * 8 + p_y + 1)==31){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit32(View view){
        if(((p_x) * 8 + p_y + 1)==32){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit33(View view){
        if(((p_x) * 8 + p_y + 1)==33){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit34(View view){
        if(((p_x) * 8 + p_y + 1)==34){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit35(View view){
        if(((p_x) * 8 + p_y + 1)==35){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit36(View view){
        if(((p_x) * 8 + p_y + 1)==36){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit37(View view){
        if(((p_x) * 8 + p_y + 1)==37){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit38(View view){
        if(((p_x) * 8 + p_y + 1)==38){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit39(View view){
        if(((p_x) * 8 + p_y + 1)==39){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit40(View view){
        if(((p_x) * 8 + p_y + 1)==40){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit41(View view){
        if(((p_x) * 8 + p_y + 1)==41){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit42(View view){
        if(((p_x) * 8 + p_y + 1)==42){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit43(View view){
        if(((p_x) * 8 + p_y + 1)==43){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit44(View view){
        if(((p_x) * 8 + p_y + 1)==43){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit45(View view){
        if(((p_x) * 8 + p_y + 1)==45){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit46(View view){
        if(((p_x) * 8 + p_y + 1)==46){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit47(View view){
        if(((p_x) * 8 + p_y + 1)==47){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit48(View view){
        if(((p_x) * 8 + p_y + 1)==47){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit49(View view){
        if(((p_x) * 8 + p_y + 1)==48){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit50(View view){
        if(((p_x) * 8 + p_y + 1)==50){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit51(View view){
        if(((p_x) * 8 + p_y + 1)==51){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit52(View view){
        if(((p_x) * 8 + p_y + 1)==52){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit53(View view){
        if(((p_x) * 8 + p_y + 1)==53){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit54(View view){
        if(((p_x) * 8 + p_y + 1)==54){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit55(View view){
        if(((p_x) * 8 + p_y + 1)==55){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit56(View view){
        if(((p_x) * 8 + p_y + 1)==56){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit57(View view){
        if(((p_x) * 8 + p_y + 1)==57){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit58(View view){
        if(((p_x) * 8 + p_y + 1)==58){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit59(View view){
        if(((p_x) * 8 + p_y + 1)==59){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit60(View view){
        if(((p_x) * 8 + p_y + 1)==60){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit61(View view){
        if(((p_x) * 8 + p_y + 1)==61){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit62(View view){
        if(((p_x) * 8 + p_y + 1)==62){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit63(View view){
        if(((p_x) * 8 + p_y + 1)==63){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit64(View view){
        if(((p_x) * 8 + p_y + 1)==64){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void changeact(View view){
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        bundle.putIntArray("check0",knight.check[0]);
        bundle.putIntArray("check1",knight.check[1]);
        bundle.putIntArray("check2",knight.check[2]);
        bundle.putIntArray("check3",knight.check[3]);
        bundle.putIntArray("check4",knight.check[4]);
        bundle.putIntArray("check5",knight.check[5]);
        bundle.putIntArray("check6",knight.check[6]);
        bundle.putIntArray("check7",knight.check[7]);
        bundle.putIntArray("check2_0",knight.check2[0]);
        bundle.putIntArray("check2_1",knight.check2[1]);
        bundle.putIntArray("check2_2",knight.check2[2]);
        bundle.putIntArray("check2_3",knight.check2[3]);
        bundle.putIntArray("check2_4",knight.check2[4]);
        bundle.putIntArray("check2_5",knight.check2[5]);
        bundle.putIntArray("check2_6",knight.check2[6]);
        bundle.putIntArray("check2_7",knight.check2[7]);
        bundle.putInt("start_X",knight.position_X);
        bundle.putInt("Start_y",knight.position_Y);
        bundle.putInt("Hitnumber",hitnumber);
        bundle.putInt("Missnumber",missnumber);
        bundle.putInt("Rednumber",rednumber);
        bundle.putInt("Speed",leg);
        bundle.putDouble("Score",Score);
        continue2=1;
        bundle.putInt("Continue",continue2);
        intent.putExtras(bundle);
        intent.setClass(MainActivity.this,MainActivity2.class);
        startActivity(intent);
    }
    public void next1(){
        if (knight.checking == 1) {

        } else if(knight.checking == 0){
            knight.check2[p_x][p_y]=1;
            rednumber++;
            b[(p_x) * 8 + p_y + 1].setText("");
            checking();
            knight.next();
            p_x = knight.position_X;
            p_y = knight.position_Y;
            b[(p_x) * 8 + p_y + 1].setText("@");
            b[(p_x) * 8 + p_y + 1].setTextSize(25);
            output.setText(Long.toString(Math.round(knight.position_X + 1)) + ","
                    + Long.toString(Math.round(knight.position_Y + 1)));
            float a=hitnumber;
            float b=rednumber;
            float c=missnumber;
            Score =a/b;
            Score = Score*100-c;
            Score = (float)(Math.round(Score*1))/1;
            scoreoutput.setText("Score: "+Score);
        }

    }


    public void autorunning()  {
        int timeset=500;
        if(leg==3){
        timeset=500;
        }
        if(leg==2){
        timeset=1000;
        }
        if(leg==1){
        timeset=2000;
        }
        autoset=0;
        int finalTimeset = timeset;
        Runnable task = new Runnable() {
            @Override
            public void run() {
                if(autoset==0){
                next1();
                }

                if(autoset==0){handler.postDelayed(this, finalTimeset);}
            }
        };
        handler.post(task);
    }

    public void restart(View view){

        b[(p_x)*8+p_y+1].setText("");
        knight.startgame();
        b[(knight.position_X) * 8 + knight.position_Y + 1].setText("");
        reset();     //change background color

        b[(start_x)*8+start_y+1].setText("");
        knight.Reset();
        start_x=knight.position_X;
        start_y= knight.position_Y;
        b[(start_x)*8+start_y+1].setText("@");
        knight.check[start_x][start_y]=1;
        b[(start_x)*8+start_y+1].setTextSize(25);

        Score=0;
        missnumber=0;
        hitnumber=0;


    }
    public void hit1(View view){
        if(((p_x) * 8 + p_y + 1)==1){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit2(View view){
        if(((p_x) * 8 + p_y + 1)==2){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit3(View view){
        if(((p_x) * 8 + p_y + 1)==3){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit4(View view){
        if(((p_x) * 8 + p_y + 1)==4){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit5(View view){
        if(((p_x) * 8 + p_y + 1)==5){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }
    public void hit6(View view){
        if(((p_x) * 8 + p_y + 1)==6){
            if(knight.check2[p_x][p_y]==0){
                hitnumber++;
                hitoutput.setText("Hit:"+p_x+","+p_y+","+hitnumber);
                knight.check2[p_x][p_y]=1;
            }
        }
        else{
            missnumber++;
            missoutput.setText("Miss:"+missnumber);
        }
    }


}