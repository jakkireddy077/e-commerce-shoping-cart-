import java.util.*;

class Product {
    private String pname;
    private double price;
    private int qty;

    public Product(String pname, double price, int qty) {
        this.pname = pname;
        this.price = price;
        this.qty = qty;
    }

    public String getName() {
        return pname;
    }

    public double getPrice() {
        return price;
    }

    public int getQty() {
        return qty;
    }

    public double getTotal() {
        return price * qty;
    }
}

abstract class Discount {
    public abstract double apply(double total, ArrayList<Product> items);
}

//here for festive i gave 15%
class FestiveDiscount extends Discount {
    public double apply(double total, ArrayList<Product> items) {
        return total - (total * 0.15);
    }
}
 // here for bulk order i gave 18%
class BulkDiscount extends Discount {
    public double apply(double total, ArrayList<Product> items) {
        for (Product p : items) {
            if (p.getQty() > 5) {
                return total - (total * 0.18);
            }
        }
        return total;
    }
}
    // here for GIS  i have 30% dis
class GreatIndianSaleDiscount extends Discount {
    public double apply(double total, ArrayList<Product> items) {
        return total - (total * 0.30);
    }
}

interface Payment {
    void pay(double amt);
}

class OnlinePayment implements Payment {
    public void pay(double amt) {
        System.out.println("Total Amount Payable: " + amt);
    }
}

public class ShoppingCartSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();

        int n = sc.nextInt(); 
        sc.nextLine(); 

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");
            String nm = parts[0];
            double pr = Double.parseDouble(parts[1]);
            int q = Integer.parseInt(parts[2]);
            cart.add(new Product(nm, pr, q));
        }

        String dtype = sc.nextLine().toLowerCase().trim();

        Discount d;
        if (dtype.equals("festive")) {
            d = new FestiveDiscount();
        } else if (dtype.equals("bulk")) {
            d = new BulkDiscount();
        } else if (dtype.equals("greatindiansale")) {
            d = new GreatIndianSaleDiscount();
        } else {
            d = new FestiveDiscount(); 
        }

        
        double sum = 0;
        for (Product p : cart) {
            sum += p.getTotal();
        }

        double finalAmt = d.apply(sum, cart);

        for (Product p : cart) {
            System.out.println("Product: " + p.getName() + ", Price: " + p.getPrice() + ", Quantity: " + p.getQty());
        }

        Payment pay = new OnlinePayment();
        pay.pay(finalAmt);

        sc.close();
    }
}
