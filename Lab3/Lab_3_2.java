public class Lab_3_2 {
    public static void main(String[] args) {
        Rectangle rectangle=new Rectangle(2,4);
        rectangle.arrec();
        rectangle.perrec();

        Square square=new Square(2);
        square.arsq();
        square.persq();

        Circle circle=new Circle(3);
        circle.arcir();
        circle.prcr();


    }


}
class Rectangle{
    int len ,br;
    Rectangle (int len,int br)
    {
        this.br=br;
        this.len=len;
    }
    public void arrec()
    {
        System.out.println("Area of Rectangle="+(len*br));

    }
    public void perrec()
    {
        System.out.println("perimeter of rectange="+(2*(len+br)));

    }


}
 class Square{
    int side;
     Square (int side)
     {
         this.side=side;
     }
     public void arsq()
     {
         System.out.println("Area of Square="+(side*side));

     }
     public void persq()
     {
         System.out.println("Perimeter of Square="+(4*side));

     }

}
class Circle{
    double rad;
    Circle (int rad)
    {
        this.rad=rad;
    }
    public void arcir()
    {
        System.out.println("Area of Circle="+(3.14*rad*rad));

    }
    public void prcr()
    {
        System.out.println("Perimeter of Circle="+(2*3.14*rad));

    }

}

