package com.dsa;

import com.dsa.sorting.Mergesorting;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rad = new Random();
        int[] arr = new int[10000000];
        for(int i=0; i<arr.length; i++) {
            arr[i] = rad.nextInt(100000);
        }
        Mergesorting sorting = new Mergesorting();

        long stTime = System.nanoTime();
        sorting.mergesort(arr);
        long elapsedNs = System.nanoTime()-stTime;
        double elapsedMs = elapsedNs / 1_000_000.0;

        //printArray(arr);
        //System.out.println();
        System.out.println("Time taken :"+elapsedMs+" ms");
    }

    private static void printArray(int[] arr) {
        for(int i:arr){
            System.out.print(i+" ");
        }
    }

}