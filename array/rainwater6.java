public class rainwater6 {
    public static void main(String[] args) {
    /*
    接雨水
    给定 n个非负整数表示每个宽度为1的柱子的高度图,计算按此排列的柱子，下雨之后
    能接多少雨水
    输入:height=[0,1,0,2,1,0,1,3,2,1,2,1]
    输出：6
    解释:下面是由数组[O,1,0,2,1,0,1,3,2,1,2,1]表示的高度图,在这种情况下，可以接6
    个单位的雨水（蓝色部分表示雨水)
     */
        int[]arr={0,1,0,2,1,0,1,3,2,1,2,1};
        int[] left=new int[arr.length];
        int temp=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(temp>arr[i]){
                left[i]=temp;
            }else{
                left[i]=arr[i];
                temp=arr[i];
            }
        }
        int[] right=new int[arr.length];
        temp=arr[arr.length-1];
        for (int i = arr.length-1; i >=0; i--) {
            if(temp>arr[i]){
                right[i]=temp;
            }else{
                right[i]=arr[i];
                temp=arr[i];
            }
        }
        int[] result=new int[arr.length];
        for (int i = 0; i < right.length; i++) {
            if(right[i]<left[i]){
                result[i]=right[i];
            }else{
                result[i]=left[i];
            }
        }
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
        }
        System.out.println();
        int sum=0;
        for (int i = 0; i < result.length; i++) {
            sum+=result[i]-arr[i];
        }
        System.out.println(sum);
        }


    }

