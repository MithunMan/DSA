package com.Array.Question;

import java.util.Locale;
import java.util.Scanner;

public class StrRmA {
    public static void main(String[] args){
        //String str="mithun man";
        //str.toLowerCase();
        StringBuilder builder=new StringBuilder();
        int i=0;

        System.out.println("enter the string: ");
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        str.toLowerCase();

        while(i<str.length()){

            if(str.charAt(i)!='a'){
                builder.append(str.charAt(i));
            }
            i++;
        }
        System.out.println((builder));
    }
}
