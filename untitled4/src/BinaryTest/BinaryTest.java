package BinaryTest;

import java.sql.SQLOutput;
import java.util.Arrays;

public class BinaryTest {
    public static void main(String[] args) {
        int[]a={2,4,6,8,10};
        int target=9;
        BinarySearch bs=new BinarySearch();
        int i=bs.BinSearch(a,target);
        System.out.println(i);
    if(i<0){
        int insertIndex = Math.abs(i + 1);
        int[]b=new int[a.length+1];
        System.arraycopy(a,0,b,0,insertIndex);
        b[insertIndex]=target;
        System.arraycopy(a,insertIndex,b,insertIndex+1,a.length-insertIndex);
        System.out.println(Arrays.toString(b));
    }
    }
  }

