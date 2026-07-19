import java.util.*;
public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        float result = 0;
        float num1 = 0;
        float num2 = 0;   

        //displaying options
        System.out.println("---- Calculator ----");
        System.out.println();
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. modulus");
        System.out.println("6. Exit");
        while ((choice <=5)) {

        //taking their choice i.e.,processor
        System.out.println("Enter your choice :");
        choice=sc.nextInt();
       
        //taking values input 
        if ((choice >=1)&&(choice <=5)) {
        System.out.println("Enter the value of first number :");
        num1=sc.nextFloat();
        System.out.println("Enter the value of second number :");
        num2=sc.nextFloat();
        System.out.println("Calculation result :");
        }

        if ((choice >1) || (choice <6)) {
        //switch for selecting the process
        switch (choice) {
            case 1:result = num1+num2;
            System.out.println(result);
            break;
            case 2:result = num1-num2;
            System.out.println(result);
            break;
            case 3: result = num1*num2;
            System.out.println(result);
            break;
            case 4:result = num1/num2;
            System.out.println(result);
            break;
            case 5:result = num1%num2;
            System.out.println(result);
            break;
            case 6:System.out.println("Thank you for using our application.");
            System.out.println("Visit Again...!");
            break;
            default:System.out.println("Invalid choice.!");
        }
        }
        }
        sc.close();
    }
}