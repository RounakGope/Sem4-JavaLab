import java.util.Scanner;

public class Student {
    int USN;
    String name;
    String branch;
    long phone;
    Student(int usn,String name,String branch,long phone)
    {
        this.branch=branch;
        this.name=name;
        this.phone=phone;
        this.USN=usn;

    }
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);

        System.out.println("Enter The number of Student object you want to make ");
        int n= in.nextInt();
        Student arr[] =new Student[n];

        for (int i = 1; i <= n; i++) {

            System.out.println("Enter Name For Student"+i);
             in.nextLine();
            String name=in.nextLine();

            System.out.println("Enter USN For Student"+i);
            int usn= in.nextInt();
            in.nextLine();
            System.out.println("Enter Branch For Student"+i);
            String branch= in.nextLine();
            System.out.println("Enter Phone For Student"+i);
            Long phone= in.nextLong();
            arr[i-1]=new Student(usn,name,branch,phone);

        }
        for (int i = 1; i <= n; i++) {
            System.out.println("The Values of N Student Objects ");
            System.out.println(" USN For Student"+i+"-    "+arr[i-1].USN);

            System.out.println(" Name For Student"+i+"-    "+arr[i-1].name);

            System.out.println(" Branch For Student"+i+"-    "+arr[i-1].branch);

            System.out.println(" Phone For Student"+i+"-   "+arr[i-1].phone);


        }



    }
}
