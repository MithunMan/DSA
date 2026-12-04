package com.Array;

public class EvenDigit {
    public static void main(String[] args){
        int[] arr=new int[]{22,33,4,5,666,777};
        int ans=findDigit(arr);
        System.out.println(ans);
    }
    public static int findDigit(int[] arr){
        int c=0;
        for(int i=0;i<arr.length;i++){
            int num=arr[i];
            int count=0;
            while(num!=0){
                count++;
                num/=10;
            }
            if (count%2==0){
                c++;
            }
        }
        return c;
    }
}
