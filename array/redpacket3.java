import java.util.Random;
public class redpacket3 {
    public static void main(String[] args) {
        /*红包问题
        给你两个整数M和N, M表示红包的总额，  N表示红包的个数
        现在又N个人来抽红包，每个人都是随机的，打印每个人领的红包金额

 */
        int money=20000;//分
        int n=5;
        Random r=new Random();
        for (int i = 1; i < n; i++) {
            int mymoney=r.nextInt(money-(n-i))+1;
            money=money-mymoney;
            System.out.println("第"+(i+1)+"个人抢到"+mymoney+"分");
        }
        System.out.println("第"+n+"个人抢到"+money+"分");


    }
}
