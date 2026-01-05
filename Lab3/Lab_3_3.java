import java.util.Scanner;

public class Lab_3_3 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter  total electricity units consumed: ");
        double units = in.nextDouble();

        double baseBill = calculate(units);
        double surcharge = baseBill * 0.20;

        double totalBill = baseBill + surcharge;

        System.out.println("Total Units Consumed"+ units);
        System.out.println("Base Charge"+ baseBill);


        System.out.println("Surcharg"+ surcharge);

        System.out.println("Total Electricity Bill: "+totalBill);
    }

    public static double calculate(double units) {
        double bill = 0.0;
        double remainingUnits = units;

        if (remainingUnits > 0) {
            double chargedUnits = Math.min(remainingUnits, 50.0);
            bill += chargedUnits * 0.50;


            remainingUnits -= chargedUnits;
        }

        if (remainingUnits > 0) {

            double chargedUnits = Math.min(remainingUnits, 100.0);
            bill += chargedUnits * 0.75;
            remainingUnits -= chargedUnits;
        }

        if (remainingUnits > 0) {
            double chargedUnits = Math.min(remainingUnits, 100.0);
            bill += chargedUnits * 1.20;


            remainingUnits -= chargedUnits;
        }

        if (remainingUnits > 0) {


            bill += remainingUnits * 1.50;
        }

        return bill;
    }
}