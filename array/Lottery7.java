import java.util.Random;
import java.util.Scanner;

public class Lottery7 {
    public static void main(String[] args) {
        /*
        彩票规则:
    前区:1~35选5个号码(唯一）
    后区：1~12选2个号码（唯一）
    跨区可重复
    中奖规则:
    一等奖：5+2
    二等奖：5+1
    三等奖:5+0/4+2
    四等奖:4+1/3+2
    五等奖:4+0/3+1/2+2
    六等奖：3+0/1+2/2+1/0+2
         */
        int[] arr = createlotterynum();
        System.out.print("中奖号码为：");
        print(arr);
        int[] buy = buynum();
        System.out.print("您购买的号码为：");
        print(buy);
        int count1 = count(arr, buy, 0, 5);
        int count2 = count(arr, buy, 5, 7);
        if(count1==5&&count2==2){
            System.out.println("恭喜中奖一等奖！");
        }
        if(count1==5&&count2==1){
            System.out.println("恭喜中奖二等奖！");
        }
        if(count1==5&&count2==0||count1==4&&count2==2){
            System.out.println("恭喜中奖三等奖！");
        }
        if(count1==4&&count2==1||count1==3&&count2==2){
            System.out.println("恭喜中奖四等奖！");
        }
        if(count1==4&&count2==0||count1==3&&count2==1||count1==2&&count2==2){
            System.out.println("恭喜中奖五等奖！");
        }
        if(count1==3&&count2==0||count1==2&&count2==2||count1==1&&count2==2||count1==0&&count2==2){
            System.out.println("恭喜中奖六等奖！");
        }

    }
    public static int[] createlotterynum() {
        int[] arr = new int[7];
        Random random = new Random();
        for (int i = 0; i < 5; ) {
            int num = random.nextInt(1, 36);
            while (check(num, arr, 0, 5)) {
                arr[i] = num;
                i++;
            }
        }
        for (int i = 5; i < 7; ) {
            int num = random.nextInt(1, 13);
            while (check(num, arr, 5, 7)) {
                arr[i] = num;
                i++;
            }
        }
        return arr;
    }
    public static boolean check(int num,int[] arr,int start,int end){
        boolean flag=true;
        for (int i = start; i < end; i++) {
            if (num==arr[i]){
                flag=false;
                break;
            }
        }
        return flag;
    }
    public static void print(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            if(i==arr.length-1){
                System.out.print(arr[i]);
            }else{
                System.out.print(arr[i]+",");
            }
        }
        System.out.println();
    }
    public static int[] buynum(){
        int[] arr = new int[7];
        for (int i = 0; i < 5; ) {
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入第"+(i+1)+"个号码：");
            int num = sc.nextInt();
            while (check(num, arr, 0, 7)) {
                arr[i] = num;
                i++;
            }
        }
        for (int i = 5; i < 7; ) {
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入第"+(i+1)+"个号码：");
            int num = sc.nextInt();
            while (check(num, arr, 5, 7)) {
                arr[i] = num;
                i++;
            }
        }
        return arr;
    }
    public static int count(int[] arr1,int[] arr2,int start,int end){
        int count=0;
        for (int i = start; i < end; i++) {
            for (int j = start; j < end; j++) {
                if (arr1[i]==arr2[j]){
                    count++;
                }
            }
        }
        return count;

    }

}
