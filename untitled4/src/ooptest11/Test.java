package ooptest11;

import java.sql.SQLOutput;

public class Test {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        ArrayUitl.printArr(arr);
        double avg=ArrayUitl.GetAverage(arr);
        System.out.println("Average is "+avg);
    }
}
