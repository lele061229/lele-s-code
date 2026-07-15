package Myalgorithm;

import java.util.Arrays;

public class DoubleSearch2 {
    private static int target;

    public static int DoubleSearch2(int[] a, int target){
        int i=0,j=a.length;
        while(1<j-i){
            int mid=i+(j-i)/2;
            if(target<a[mid]){
                j=mid;
            }else {
                i=mid;
            }
        }
        if(target==a[i]){
            return i;
        }else{
            return -1;
        }

    }
    public static void increaseArray(int[] a,int[] b) {
        b = new int[a.length + 1];
        int i = DoubleSearch2(a, target);
        if (i < 0) {
            int insertIndex = Math.abs(i + 1);
            b[insertIndex] = target;
            System.arraycopy(a, 0, b, 0, insertIndex);
            System.arraycopy(a, insertIndex, b, insertIndex + 1, a.length - insertIndex);
            System.out.println(Arrays.toString(b));
        }


    }
}
