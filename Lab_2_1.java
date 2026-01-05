import java.util.Scanner;

public class Lab_2_1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a , b , c");
        int a =in.nextInt();
        int b= in.nextInt();
        int c=in.nextInt();

        double d= (b*b)-(4*a*c);
        if(d>0)
        {
            double sol1=((-b)+Math.sqrt(d))/(2*a);
            double sol2=((-b)-Math.sqrt(d))/(2*a);
            System.out.println("There will be two solution "+sol1+", "+sol2);


        } else if (d==0) {
            double solution=((-b)+Math.sqrt(d))/(2*a);
            System.out.println("One real solution"+solution);

        }
        else
            System.out.println("No real solution");
    }
}
