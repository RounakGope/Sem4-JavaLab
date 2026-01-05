public class Lab_3_4 {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            double random=Math.random();
            if(random>0.5)
                System.out.println("Greater than 0.5="+random);
            else if (random<0.5) {
                System.out.println("Leass than 0.5 "+random);

            }
            else
                System.out.println("Equals 0.5");

        }
    }
}
