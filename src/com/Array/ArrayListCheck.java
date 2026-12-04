package com.Array;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListCheck {

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        //-----1D ARRAYLIST----//
        System.out.println("1D arrayList");
        ArrayList<Integer> list=new ArrayList<>(5);

        list.add(4);
        list.add(33);
        System.out.println(list);
        System.out.println(list.contains(20));
        list.set(1,50);
        list.remove(0);

        System.out.println("please enter the element of the 1D array: ");
        for(int i=0;i<5;i++){
            list.add(sc.nextInt());
        }
        System.out.println("after inserting some element :" + list);

        //----2D ARRAYLIST---//
        System.out.println("2D ArrayList");
        ArrayList<ArrayList<Integer>> list2=new ArrayList<>(3);

        for(int i=0;i<3;i++){
            list2.add(new ArrayList<Integer>());
        }

        System.out.println("please enter the element of the 2D array: ");

        for(int i=0;i<list2.size();i++){
            for(int j=0;j<4;j++){

                list2.get(i).add(sc.nextInt());
            }
        }

        System.out.println("the 2D list after adding element: " +list2);
    }
}
