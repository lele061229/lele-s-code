import java.util.Scanner;
public static class DoubleSearch {
    public static int doubleSearch(int[] a,int target){
        int i=0,j=a.length-1;
        while(i<=j){
            int mid=(i+j)/2;
            if(a[mid]<target){
                i=mid+1;
            }
            else if(target<a[mid]){
                j=mid-1;
            }else{
                return mid;
            }
        }
        return -1;
    }
}


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String line=sc.nextLine();
        String[] strArr=line.trim().split("\\s+");
        int[] arr=new int[strArr.length];
        for(int i=0;i<strArr.length;i++){
            arr[i]=Integer.parseInt(strArr[i]);
        }
        DoubleSearch search=new DoubleSearch();
        int result=search.doubleSearch(arr,5);
        System.out.println(result);
        sc.close();
    }



