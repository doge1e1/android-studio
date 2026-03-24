package com.example.lab2;

import java.text.DecimalFormat;

public class cal {
    public int height;
    public double weight;
    public int activity;
    public int gender;
    public int standardweight;
    public double weightaveragedown;
    public double weightaverageup;
    public int caleachday;
    public DecimalFormat decimalFormat = new DecimalFormat(".0");

    public cal(){
        gender=1;
        standardweight=0;
        weightaveragedown=0;
        weightaverageup=0;
        caleachday=0;
    }
    public void changegender(){
        if(gender==1){
            gender=0;
        }
        else{
            gender=1;
        }
    }
    public int getgender(){
        if(gender==1){
            return 1;
        }
        else{
            return 0;
        }
    }
    public void setHeight(int h){
        height=h;
    }
    public void setWeight(double w){
        weight = w;
    }
    public void setActivity(int act){
        activity=act;
    }
    public void compstandard(){
        if(gender==1){
            standardweight=(int) ((height-80)*0.7);

        }
        else{
            standardweight=(int) ((height-70)*0.6);

        }

    }
    public double getStandardweight(){
        return standardweight;
    }
    public void compavgweightdown(){
        weightaveragedown=standardweight*0.9;
    }
    public double getWeightaveragedown(){
        return weightaveragedown;
    }
    public void compavgweightup(){
        weightaverageup=standardweight*1.1;

    }
    public double getWeightaverageup(){
        return weightaverageup;
    }
    public void compcaleachday(){
        if(activity==1){
            if(weight<weightaveragedown){
                caleachday=35*standardweight;
            }
            else if(weight>=weightaveragedown&&weight<weightaverageup){
                caleachday=30*standardweight;
            }
            else {
                caleachday=25*standardweight;
            }
        }
        else if(activity==2){
            if(weight<weightaveragedown){
                caleachday=40*standardweight;
            }
            else if(weight>=weightaveragedown&&weight<weightaverageup){
                caleachday=35*standardweight;
            }
            else {
                caleachday=30*standardweight;
            }
        }
        else{
            if(weight<weightaveragedown){
                caleachday=35*standardweight;
            }
            else if(weight>=weightaveragedown&&weight<weightaverageup){
                caleachday=40*standardweight;
            }
            else {
                caleachday=35*standardweight;
            }
        }

    }
    public double getCaleachday(){
        return caleachday;
    }


}
