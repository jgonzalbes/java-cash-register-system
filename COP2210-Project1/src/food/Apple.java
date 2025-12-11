package food;

public class Apple {
    private String type;
    private double weight;
    private double pricePreUnitWeight;

    public Apple (String type, double pricePreUnitWeight, double weightInGrams){
        weight = 0.00220 * weightInGrams;
        this.type = type;
        this.pricePreUnitWeight = pricePreUnitWeight;
    }
    public String getType (){
        return this.type;
    }
    public double getWeight (){
        return this.weight;
    }
    public double getPricePreUnitWeight() {
        return this.pricePreUnitWeight;
    }
    public void setPricePreUnitWeight (double pricePreUnitWeight, String personal){
        this.pricePreUnitWeight = pricePreUnitWeight;
        this.type = personal;
    }
    public void displayInfo(){
        System.out.println("==========================================");
        System.out.println("Apple Info");
        System.out.println("==========================================");
        System.out.printf("Type:\t\t\t\t %-15s\n", type);
        System.out.printf("Weight:\t\t\t\t %-6.4f lbs\n", weight);
        System.out.printf("Price Pre Unit:\t\t %-10.2f\n", pricePreUnitWeight);
        System.out.printf("Price:\t\t\t\t $%-14.2f\n", price());
    }
    public double price(){
        double price = weight * pricePreUnitWeight;
        return price;
    }
}

