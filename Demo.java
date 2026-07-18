class calculator{
    int a;
    public int add(int a,int b){
        int result=a+b;
        return result;
    }
}
public class Demo {

    public static void main(String[] args) {
        int num1=4;
        int num2=5;
        calculator calc=new calculator();
        int result =calc.add(num1,num2);
        System.out.println(result);
    }
}