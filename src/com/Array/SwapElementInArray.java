package com.Array;

import java.util.Arrays;

public class SwapElementInArray {
    public static void main(String[] args){

        int[] arr={1,2,3,4,5};
        int i=0;
        int j=arr.length-1;
        while(i<=arr.length/2 && j>=i){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;

        }
        System.out.print(Arrays.toString(arr));
    }
}
