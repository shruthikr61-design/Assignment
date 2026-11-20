import java.util.ArrayList;

class Product {
    int productId;
    String productName;
    double price;
    int quantity;

    // Parameterized constructor
    Product(int productId, String productName,
            double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
}

public class Program_Arrarylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // Create ArrayList
        ArrayList<Product> products = new ArrayList<>();

        // Add products
        products.add(new Product(101, "Laptop", 55000, 5));
        products.add(new Product(102, "Mouse", 800, 10));
        products.add(new Product(103, "Keyboard", 1500, 0));

        // 1. Display all products
        System.out.println("All Products:");
        for (Product p : products) {
            System.out.println(p.productId + " " +
                p.productName + " " + p.price + " " +
                p.quantity);
        }

        // 2. Display products with quantity less than 5
        System.out.println("\nProducts with quantity less than 5:");
        for (Product p : products) {
            if (p.quantity < 5) {
                System.out.println(p.productName);
            }
        }

        // 3. Find the most expensive product
        Product expensive = products.get(0);

        for (Product p : products) {
            if (p.price > expensive.price) {
                expensive = p;
            }
        }

        System.out.println("\nMost Expensive Product:");
        System.out.println(expensive.productName +
                           " - Rs." + expensive.price);

        // 4. Calculate total inventory value
        double totalValue = 0;

        for (Product p : products) {
            totalValue += p.price * p.quantity;
        }

        System.out.println("\nTotal Inventory Value: Rs." +
                           totalValue);

        // 5. Update Mouse price to 1000
        for (Product p : products) {
            if (p.productName.equals("Mouse")) {
                p.price = 1000;
            }
        }

        System.out.println("\nMouse price updated to Rs.1000");

        // 6. Remove products whose quantity is zero
        products.removeIf(p -> p.quantity == 0);

        // 7. Display final product list
        System.out.println("\nFinal Product List:");

        for (Product p : products) {
            System.out.println("Product ID: " + p.productId);
            System.out.println("Product Name: " + p.productName);
            System.out.println("Price: Rs." + p.price);
            System.out.println("Quantity: " + p.quantity);
            System.out.println("--------------------");
        }
    }




	}


