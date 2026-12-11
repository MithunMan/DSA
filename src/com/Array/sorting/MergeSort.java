package com.Array.sorting;

import java.util.Arrays;

public class MergeSort {

    public static void main(String[] args){
        int[] arr=new int[]{3,5,2,1,4};
        mergeSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    static void mergeSort(int[] arr,int low,int high){
        if(arr.length==1){
            return ;
        }
        if(low<high) {

            int mid = (low + high) / 2;
            mergeSort(arr, low, mid);
            mergeSort(arr, mid + 1, high);
            merge(arr, low, mid, high);
        }
    }
    static void merge(int[] arr,int low,int mid,int high){
       int[] arr2=new int[high-low+1];
       int i=low;
       int j=mid+1;
       int k=0;
        while(i<=mid && j<=high) {
            if (arr[i] < arr[j]) {
            arr2[k]=arr[i];
            i++;
            k++;
            }
            else{
                arr2[k]=arr[j];
                j++;
                k++;
            }
        }
        while(i<=mid){
            arr2[k++]=arr[i++];
        }
        while(j<=high){
            arr2[k++]=arr[j++];
        }
        i=0;
        while(low<=high && i<arr2.length){
            arr[low]=arr2[i];
            low++;
            i++;
        }


    }

}
