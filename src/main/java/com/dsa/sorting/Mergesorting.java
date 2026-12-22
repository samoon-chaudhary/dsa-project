package com.dsa.sorting;

public class Mergesorting {
    public void mergesort(int[] arr) {
        int n = arr.length;
        if(n < 2) return;

        int mid = n/2;
        int[] leftArr = new int[mid];
        int[] rightArr = new int[arr.length-mid];

        for(int i=0; i<mid; i++) {
            leftArr[i] = arr[i];
        }
        for(int j=mid; j<arr.length; j++) {
            rightArr[j-mid] = arr[j];
        }

        mergesort(leftArr);
        mergesort(rightArr);

        merge(arr, leftArr, rightArr);
    }

    private void merge(int[] arr, int[] leftArr, int[] rightArr) {
        int l=0, r=0, k=0;

        while(l<leftArr.length && r<rightArr.length) {
            if(leftArr[l] <= rightArr[r]) {
                arr[k] = leftArr[l];
                l++;
            } else {
                arr[k] = rightArr[r];
                r++;
            }
            k++;
        }

        while(l < leftArr.length) {
            arr[k] = leftArr[l];
            l++;
            k++;
        }

        while(r < rightArr.length) {
            arr[k] = rightArr[r];
            r++;
            k++;
        }
    }
}
