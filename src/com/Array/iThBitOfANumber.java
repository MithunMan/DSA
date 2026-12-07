package com.Array;

public class iThBitOfANumber {


    public static void main(String[] args){
        int num=11;
        int bitPos=2;
        printTheIthBit(num,bitPos,0);
    }
    public static void printTheIthBit(int num,int bitPos,int count){

            count++;

        if(num==0||num==1){
            if(bitPos==count){
                System.out.println(num);
                return ;
            }
            return ;
        }
        int bit=num%2;
        printTheIthBit(num/2,bitPos,count);
        if(count==bitPos){
            System.out.println(bit);
        }
    }
}
