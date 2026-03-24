package com.example.lab1;

import java.text.DecimalFormat;

public class HI {
    public int celsius;
    public int humidity;
    public double hi_double;
    public String hi_string="";
    public DecimalFormat decimalFormat = new DecimalFormat(".0");

    public HI(){
        celsius=28;
        humidity=50;
        hi_double=0;
        hi_string="";
    }
    public  void addcel(){
        celsius++;
        if(celsius>50){
            celsius=15;
        }
    }
    public void minuscel(){
        celsius--;
        if(celsius<15){
            celsius=50;
        }
    }
    public  void addhum(){
        humidity++;
        if(humidity>90){
            humidity=40;
        }
    }
    public void minushum(){
        humidity--;
        if(humidity<40){
            humidity=90;
        }
    }
    public Integer getcel(){
        return celsius;
    }
    public Integer gethum(){
        return humidity;
    }
    public String gethi(){
        double temp;
        temp=(-8.78469475556)+(1.61139411*celsius)+(2.33854883889*humidity)+(-0.14611605*celsius*humidity)+(-0.012308094*Math.pow(celsius,2))+(-0.0164248277778*Math.pow(humidity,2))+(0.002211732*Math.pow(celsius,2)*humidity)+(0.00072546*celsius*Math.pow(humidity,2))+(-0.000003582*Math.pow(celsius,2)*Math.pow(humidity,2));
        hi_string=decimalFormat.format(temp);
        return hi_string;
    }
    public String resethi(){
        hi_string="";
        return hi_string;
    }
    public void resetcel(){
        celsius=28;
    }
    public void resethum() {
        humidity=50;
    }



}
