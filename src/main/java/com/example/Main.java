package com.example;


import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Main main = new Main();
        int[] arr = {1,2,5,6,7,8};
        System.out.println(main.twoSums(arr, 20));;
        System.out.println(main.twoSums(arr, 13));;
    }

    private String twoSums(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            int targetToFind = target - arr[i];
            int secondArgument = arr[findSecondArgument(arr, targetToFind)];
            if (arr[i] + secondArgument == target) {
                return arr[i] +"+"+ secondArgument + "=" + target;
            }
        }
        return "cannot get sum with current array " + Arrays.toString(arr);
    }
    private int findSecondArgument(int[] arr, int targetToFind) {
        int l  =0;
        int r = arr.length - 1;

        while (r != l + 1) {
            int mid = (l + r) / 2;
            if(arr[mid] > targetToFind) {
                r = mid;
            }
            else
                l = mid;
        }
        return l;
    }
}