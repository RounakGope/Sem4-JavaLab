import java.util.Scanner;

public class Lab_2_4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter Symbol that you want to perform -> + , - , / , * ");
        char x= in.next().charAt(0);

        System.out.println("Enter a and b");
        int a= in.nextInt();
        int b= in.nextInt();

        switch (x)
        {
            case '+':
                System.out.println("Addition ="+(a+b));
                break;
            case '-':
                System.out.println("Subtraction ="+(a-b));
                break;
            case '/':
                System.out.println("Division ="+(a/b));
                break;
            case '*':
                System.out.println("Multiplication ="+(a*b));
                break;
        }


    }
}
