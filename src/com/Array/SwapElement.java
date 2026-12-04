package com.Array;


import java.util.Arrays;


public class SwapElement {

    public static void swap(int[] arr,int low,int max){

        int temp=arr[low];
        arr[low]=arr[max];
        arr[max]=temp;
    }
    public static void main(String[] args){

        int[] arr={1,23,4,5,6};
       // System.out.println(Array.toString(arr));
        System.out.printf("before swapping : ");
        for(int i=0;i<arr.length;i++){
            System.out.printf(arr[i] +" ");
        }
        int low=0;
        int high=arr.length-1;
        while(low<high){
            swap(arr,low,high);
            low++;
            high--;
        }
        System.out.printf("\n after swapping : ");

     /*   for(int i=0;i<arr.length;i++){
            System.out.printf(arr[i]+ " ");
        }*/
        System.out.println(Arrays.toString(arr));
    }
}
