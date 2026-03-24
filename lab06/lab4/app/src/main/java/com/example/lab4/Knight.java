package com.example.lab4;

public class Knight {
    public int[] dic ={-2, 1, -1, 2, 1, 2,  2, 1, 2, -1, 1, -2, -1, -2, -2, -1};
    public int[][] check = new int[8][8];
    public int[][] check2 = new int[8][8];
    public int temp=0;
    public int checking;
    public int position_X;
    public int position_Y;

    public void startgame(){
        position_X=0;
        position_Y=0;
        position_X = (int)(Math.random()*8);
        position_Y = (int)(Math.random()*8);
        check[position_X][position_Y]=1;
    };

    public void Reset(){
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++) {
                check[i][j] = 0;
                check2[i][j] =0;
            }
        }
    };
    public void next(){
        int []checkingrandom =new int[8];
        int tempX =-1;
        int tempY =-1;
        while(tempX<0||tempY<0||tempX>7||tempY>7){
            temp = (int) (Math.random() * 8);
            checkingrandom[temp]=1;

            for(int i=0;i<9;i++){
                if(i==8){
                    checking=1;
                    break;
                }
                if(checkingrandom[i]==0){break;}
            }
            if(checking==1){break;}
            tempX =position_X;
            tempY =position_Y;

            tempX = tempX+ dic[temp * 2];
            tempY = tempY+ dic[temp * 2 + 1];
            if(tempX>=0&&tempY>=0&&tempX<8&&tempY<8){
                if(check[tempX][tempY]==1){
                    tempX=-1;
                }
            }
        }
        if(checking==0){
            position_X=tempX;
            position_Y=tempY;
            check[position_X][position_Y] = 1;
        }
    }

}




