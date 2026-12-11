package com.Array;
import java.util.Arrays;


public class AllSorting {

    public static void main(String[] args){
        cyclicSort();

    }
    static void cyclicSort(){
        int[] arr=new int[]{3,5,2,1,4};
        System.out.println(Arrays.toString(arr));
        int i=0;
        while(i<arr.length){
            if((arr[i]-1)!=i){
                swap(arr,i,arr[i]-1);
            }
            else{
                i++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    static void swap(int[] arr,int i,int j){
       int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

}
