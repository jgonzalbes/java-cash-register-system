package machine;

import food.Apple;
import food.Sandwich;
import transactions.Payment;

public class Register {

    private String registerID;
    private int numberOfOneDollarBills;
    private int numberOfQuarters;
    private int numberOfDimes;
    private int numberOfNickels;
    private int numberOfPennies;
    private double currentTotal;

    private static int registerCounter = 0;
    private static final String RegisterCode = "US-FL-032020-";
    private static final double DollarValue = 1.00;
    private static final double QuarterValue = 0.25;
    private static final double DimeValue = 0.10;
    private static final double NickelValue = 0.05;
    private static final double PennyValue = 0.01;

    public Register (int numberOfOneDollarBills,
                     int numberOfQuarters,
                     int numberOfDimes,
                     int numberOfNickels,
                     int numberOfPennies){

        registerCounter++;
        this.registerID = RegisterCode + registerCounter;
        this.currentTotal = 0.0;
        this.numberOfOneDollarBills = numberOfOneDollarBills;
        this.numberOfQuarters = numberOfQuarters;
        this.numberOfDimes = numberOfDimes;
        this.numberOfNickels = numberOfNickels;
        this.numberOfPennies = numberOfPennies;

    }
    private double cashValue (){
        double total = numberOfOneDollarBills * DollarValue +
                numberOfQuarters * QuarterValue +
                numberOfDimes * DimeValue +
                numberOfNickels * NickelValue +
                numberOfPennies * PennyValue;
        return total;
    }
    public void cashInfo (String personal){
        if (personal.equals("Manager")){
            System.out.println("==========================================");
            System.out.println("Register Cash Info");
            System.out.println("==========================================");
            System.out.println("Access Level:\t\t\t Valid");
            System.out.printf("Cash in the Register:\t $%-15.2f\n", cashValue());
            System.out.printf("Dollars:\t\t\t\t %-15d\n", numberOfOneDollarBills);
            System.out.printf("Quarters:\t\t\t\t %-15d\n", numberOfQuarters);
            System.out.printf("Dimes:\t\t\t\t\t %-15d\n", numberOfDimes);
            System.out.printf("Nickels:\t\t\t\t %-15d\n", numberOfNickels);
            System.out.printf("Pennies:\t\t\t\t %-15d\n", numberOfPennies);
        }
        else{
            System.out.println("==========================================");
            System.out.println("Register Cash Info");
            System.out.println("==========================================");
            System.out.println("Access Level:\t\t Not Valid by " + personal);
            System.out.println("");
        }


    }
    public void buyApple (Apple apple, Payment payment){
        System.out.println("==========================================");
        System.out.println("Register Buy Apple");
        System.out.println("==========================================");
        System.out.printf("Apple Price:\t\t $%-15.2f\n" , apple.price() );
        System.out.printf("Payment:\t\t\t $%-15.2f\n" , payment.paymentValue() );

        if(payment.paymentValue()< apple.price()){
            double shortAmount = apple.price() - payment.paymentValue();
            System.out.printf("You need:\t\t\t $%-15.2f\n", shortAmount);
            System.out.println();
            System.out.println("Sorry but you do not have enough money to buy the Apple");
            System.out.println("==========================================");
            System.out.println();

        }else {
            giveChange(apple.price(), payment);
        }
    }
    public void buySandwich (Sandwich sandwich,  Payment payment){
        System.out.println("==========================================");
        System.out.println("Register Buy Sandwich");
        System.out.println("==========================================");
        System.out.printf("Sandwich Price:\t\t $%-15.2f\n", sandwich.getPrice());
        System.out.printf("Payment:\t\t\t $%-15.2f\n", payment.paymentValue());

        if (payment.paymentValue() < sandwich.getPrice()) {
            double shortAmount = sandwich.getPrice() - payment.paymentValue();
            System.out.printf("You need:\t\t\t\t $%-15.2f\n", shortAmount);
            System.out.println();
            System.out.println("Sorry but you do not have enough money to buy the Sandwich");
            System.out.println("==========================================");
            System.out.println();
        } else {
            giveChange(sandwich.getPrice(), payment);
        }
    }
    private void giveChange (double price, Payment payment){
        numberOfOneDollarBills += payment.getNumberOfOneDollarBills();
        numberOfQuarters += payment.getNumberOfQuarters();
        numberOfDimes += payment.getNumberOfDimes();
        numberOfNickels += payment.getNumberOfNickels();
        numberOfPennies += payment.getNumberOfPennies();

        double neededChange = payment.paymentValue() -  price;
        int neededChangeWhole = (int)Math.round(neededChange * 100);
        System.out.printf("Change:\t\t\t\t $%-15.2f\n", neededChange);

        int changeDollars = neededChangeWhole / 100;
        neededChangeWhole = neededChangeWhole % 100;

        int changeQuarters = neededChangeWhole / 25;
        neededChangeWhole = neededChangeWhole % 25;

        int changeDimes = neededChangeWhole / 10;
        neededChangeWhole = neededChangeWhole % 10;

        int changeNickels = neededChangeWhole / 5;
        neededChangeWhole = neededChangeWhole % 5;

        int changePennies = neededChangeWhole;

        numberOfOneDollarBills -= changeDollars;
        numberOfQuarters -= changeQuarters;
        numberOfDimes -= changeDimes;
        numberOfNickels -= changeNickels;
        numberOfPennies -= changePennies;

        System.out.printf("Dollars:\t\t\t %-15d\n", changeDollars);
        System.out.printf("Quarters:\t\t\t %-15d\n", changeQuarters);
        System.out.printf("Dimes:\t\t\t\t %-15d\n", changeDimes);
        System.out.printf("Nickels:\t\t\t %-15d\n", changeNickels);
        System.out.printf("Pennies:\t\t\t %-15d\n", changePennies);
    }

}


