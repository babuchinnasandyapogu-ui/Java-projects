import java.util.Scanner;
class computer{
    public static void add(int a ,int b){
        Scanner sc=new Scanner(System.in);
        int a =sc.nextInt();
        int b =sc.nextInt();
        System.out.println(a*b);
    }
}
public class first{
    public static void main(String[] args){
        computer obj=new computer();
        obj.add(a,b);
    }
}