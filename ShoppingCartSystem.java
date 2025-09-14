import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Product {
    private String name;
    private double price;
    private int quantity;
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public int getQuantity() {
        return quantity;
    }
}
interface Discount {
    double applyDiscount(double totalAmount, List<Product> products);
}
class FestiveDiscount implements Discount {
    @Override
    public double applyDiscount(double totalAmount, List<Product> products) {
        return totalAmount * 0.90;
    }
}
class BulkDiscount implements Discount {
    @Override
    public double applyDiscount(double totalAmount, List<Product> products) {
        boolean isDiscountApplicable = false;
        for (Product product : products) {
            if (product.getQuantity() > 5) {
                isDiscountApplicable = true;
                break;
            }
        }

        if (isDiscountApplicable) {
            return totalAmount * 0.80;
        } else {
            return totalAmount;
        }
    }
}
class NoDiscount implements Discount {
    @Override
    public double applyDiscount(double totalAmount, List<Product> products) {
        return totalAmount;
    }
}
interface Payment {
    void pay(double amount);
}
class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
    }
}
public class ShoppingCartSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Product> cart = new ArrayList<>();
        int numberOfProducts = Integer.parseInt(scanner.nextLine());
        double totalAmount = 0.0;
        for (int i = 0; i < numberOfProducts; i++) {
            String[] productInfo = scanner.nextLine().split(" ");
            String name = productInfo[0];
            double price = Double.parseDouble(productInfo[1]);
            int quantity = Integer.parseInt(productInfo[2]);

            Product product = new Product(name, price, quantity);
            cart.add(product);
            totalAmount += product.getPrice() * product.getQuantity();
        }
        String discountType = scanner.nextLine();
        Discount discountPolicy;
        if ("festive".equalsIgnoreCase(discountType)) {
            discountPolicy = new FestiveDiscount();
        } else if ("bulk".equalsIgnoreCase(discountType)) {
            discountPolicy = new BulkDiscount();
        } else {
            discountPolicy = new NoDiscount(); 
        }
        double finalAmountPayable = discountPolicy.applyDiscount(totalAmount, cart);
        Payment paymentProcessor = new CreditCardPayment();
        paymentProcessor.pay(finalAmountPayable);
        for (Product product : cart) {
            System.out.println("Product: " + product.getName() + 
                               ", Price: " + product.getPrice() + 
                               ", Quantity: " + product.getQuantity());
        }
        
        System.out.println("Total Amount Payable: " + String.format("%.2f", finalAmountPayable));

        scanner.close();
    }
}
