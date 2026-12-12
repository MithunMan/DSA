package com.Array.sorting;

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args){
        int[] arr={5,4,3,2,1};
        quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void quickSort(int[] arr,int i,int k){
        if(i>=k)
            return ;

        int j=partition(arr,i,k);
        quickSort(arr,i,j-1);
        quickSort(arr,j+1,k);
    }
    public static int partition(int[] arr,int i,int j){
        int pivot=i;
        int start=i;
        int end=j;
        i++;
        while(i<=j){
            while( (i<= end) && (arr[i]<=arr[pivot])){
                    i++;
            }
            while((arr[j]>arr[pivot]) && j>start){
                j--;
            }
            if(i<j) {
                swap(arr, i, j);
            }
        }
        swap(arr,pivot,j);
        return j;
    }
    public static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

}
