public class Lab_3_1 {
    int roll;
    int maths;
    int physics;
    int english;
    int chemistry;
    int biology;

    Lab_3_1(int roll,int maths,int chemistry,int physics,int biology)
    {
        this.roll=roll;
        this.biology=biology;
        this.physics=physics;
        this.maths=maths;
        this.chemistry=chemistry;
    }

    public void fullmarks()
    {
        System.out.println("Roll no="+roll);

        System.out.println("Maths="+maths);

        System.out.println("English no="+english);

        System.out.println("Chemistry no="+chemistry);

        System.out.println("Physics no="+physics);

        System.out.println("biology no="+biology);

        System.out.println("Full marks="+(maths+physics+english+chemistry+biology));

    }
    public static void main(String[] args) {
        Lab_3_1 student=new Lab_3_1(1,67,87,77,67);
        student.fullmarks();


    }
}
