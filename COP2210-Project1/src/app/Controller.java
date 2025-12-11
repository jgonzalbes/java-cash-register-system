//=============================================================================
// PROGRAMMER: Juan Martin Gonzalbes
// PANTHER ID: 6592736
//
// CLASS: COP2210
// SECTION: U02
// SEMESTER: Fall 2025
// CLASSTIME: T/TH 9:30-12:15 am
//
// Project: Project 1
// DUE: 10/26/2025
//
// CERTIFICATION: I understand FIU’s academic policies, and I certify that this work is my
// own and that none of it is the work of any other person.
//=============================================================================

package app;

import food.Apple;
import food.Sandwich;
import machine.Register;
import transactions.Payment;


public class Controller {

    public static void main(String[] args) {

        System.out.println("===============================================");
        System.out.println("COP 2210 - Project 1 Output");
        System.out.println("Juan Martin Gonzalbes:");
        System.out.println("6592736");
        System.out.println("UO2 ");
        System.out.println("===============================================");
        System.out.println("\n");

        Register register = new Register(15,
                20,
                10,
                20,
                50);

        register.cashInfo("Manager");
        register.cashInfo("Staff");


        Apple grannySmith = new Apple("Granny Smith", 140, 1.51);
        grannySmith.displayInfo();
        Payment applePayment1 = new Payment(10,0,0,0,47);
        applePayment1.displayInfo();

        register.buyApple(grannySmith, applePayment1);
        register.cashInfo("Manager");


        Apple macintosh = new Apple("Macintosh", 1.70, 150);
        macintosh.displayInfo();

        Payment applePayment2 = new Payment(0, 2, 0, 0, 0);
        applePayment2.displayInfo();

        register.buyApple(macintosh, applePayment2);
        register.cashInfo("Manager");


        Sandwich sandwich = new Sandwich(true, true, true);
        sandwich.displayInfo();

        Payment sandwichPayment1 = new Payment(5, 2, 1, 1, 2);
        sandwichPayment1.displayInfo();

        register.buySandwich(sandwich, sandwichPayment1);
        register.cashInfo("Manager");

        boolean meat;
        boolean cheese;
        boolean veggies;

        System.out.println("");

        for (int i = 0; i < 8; i++) {
            if (i == 0) {
                meat = true;
                cheese = true;
                veggies = true;
            } else if (i == 1) {
                meat = true;
                cheese = true;
                veggies = false;
            } else if (i == 2) {
                meat = true;
                cheese = false;
                veggies = true;
            } else if (i == 3) {
                meat = true;
                cheese = false;
                veggies = false;
            } else if (i == 4) {
                meat = false;
                cheese = true;
                veggies = true;
            } else if (i == 5) {
                meat = false;
                cheese = true;
                veggies = false;
            } else if (i == 6) {
                meat = false;
                cheese = false;
                veggies = true;
            } else {
                meat = false;
                cheese = false;
                veggies = false;
            }
            Sandwich loopSandwich = new Sandwich(meat, cheese, veggies);
            Payment loopPayment = new Payment(10, 0, 0, 0, 0);

            loopSandwich.displayInfo();
            loopPayment.displayInfo();
            register.buySandwich(loopSandwich, loopPayment);
            register.cashInfo("Manager");
            System.out.println("===========================================================");
            System.out.println("===========================================================");
        }


    }

}

