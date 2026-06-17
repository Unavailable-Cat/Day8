
@FunctionalInterface
interface DiscountCalculator{
    double calculateDiscount(double amount);
}

public class Task4 {
    public static void main(String[] args) {
        DiscountCalculator calculator= amount -> amount>1000?0.1*amount:0.05*amount;

        System.out.println("Discount on Rs 500 is Rs"+calculator.calculateDiscount(500));
        System.out.println("Discount on Rs 1500 is Rs"+calculator.calculateDiscount(1500));
    }
}
