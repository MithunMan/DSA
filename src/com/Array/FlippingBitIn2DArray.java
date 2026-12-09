package com.Array;

import java.util.Arrays;

public class FlippingBitIn2DArray {
    public static void main(String[] args){
        int[][] image=new int[][]{{1,0,1},{1,1,1},{0,1,1}};

        System.out.println(Arrays.deepToString(flipAndInvertImage(image)));
    }
        public static  int[][] flipAndInvertImage(int[][] image) {

            for(int i=0;i<image.length;i++){
                int k=0;
                int j=image[i].length-1;
                while(k<=image[i].length/2 && j>=k){

                    int temp=image[i][k];
                    image[i][k]=image[i][j];
                    image[i][j]=temp;
                    k++;
                    j--;
                }
            }
            for(int i=0;i<image.length;i++){
                for(int j=0;j<image[i].length;j++){
                    if(image[i][j]==1){
                        image[i][j]=0;
                    }
                    else{
                        image[i][j]=1;
                    }
                }
            }
            return image;

        }

}
