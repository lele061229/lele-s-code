package Myalgorithm;

public class LeftmostBinarySearch {
    public static int binarySearch(int[] a,int target){
        int i=0,j=a.length-1;

        while(i<=j){
            int mid=(i+j)>>>2;
            if(a[mid]<target){
                i=mid+1;
            }else {
                j=mid-1;
            }
        }
        return i;
    }
}
