public class median4 {
    public static void main(String[] args) {
        int[] arr1={1,3,5,7,9};
        int[] arr2={2,4};
        double number=findMedianSortedArrays(arr1,arr2);
        System.out.println(number);


    }
    public static double findMedianSortedArrays(int[] arr1, int[] arr2) {
        int []arr=new int[arr1.length+arr2.length];
        int index1=0;
        int index2=0;
        for (int i = 0; i < arr.length; i++) {
            if(index1==arr1.length){
                arr[i]=arr2[index2];
                index2++;
                continue;
            }
            if(index2==arr2.length){
                arr[i]=arr1[index1];
                index1++;
                continue;
            }
           if(arr1[index1]<arr2[index2]){
               arr[i]=arr1[index1];
               index1++;
           }else{
               arr[i]=arr2[index2];
               index2++;
           }

           }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");

        }
        if(arr.length%2==0){
            return (arr[arr.length/2]+arr[arr.length/2-1])/2.0;
        }else{
            return arr[arr.length/2];
        }
        }
    }
    /*
    public static double findMedianSortedArrays(int[] arr1, int[] arr2) {
        int[] arr=new int[arr1.length+arr2.length];
        int index1=0;
        for(int i=0;i<arr.length;i++){
            arr[i]=arr1[index1];
            index1++;
        }
        int index2=0;
        for(int i=0;i<arr.length;i++){
            arr[i+arr1.length]=arr2[index2];
            index2++;
        }


    }*/

