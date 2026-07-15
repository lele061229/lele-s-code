package BinaryTest;

public class BinarySearch{

    //二分查找基础版
    public int BinSearch(int[]a,int target){
    int i=0,j=a.length-1;
    while(i<=j){
        int m=(i+j)>>>1;
        if(a[m]<target){
            i=m+1;
        }else if(target<a[m]){
            j=m-1;
        }
        if(a[m]==target){
            return m;
        }

    }
        return -(i+1);
    }
    //二分查找--相同元素取最左边
    public int BinSearchLeftmost1(int[]a,int target){
        int i=0,j=a.length-1;
        int candidate=-1;
        while(i<=j){
            int m=(i+j)>>>1;
            if(a[m]<target){
                i=m+1;
            }else if(target<a[m]){
                j=m-1;
            }
            if(a[m]==target){
                return m;
            }
            //记录候选者位置            candidate=m;
            j=m-1;
            //RIghtmost    j=m+1
        }
        //记录侯选位置

        return candidate ;
    }


}