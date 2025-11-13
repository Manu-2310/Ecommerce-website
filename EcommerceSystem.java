import java.util.*;

// ===== Abstract Base Class: Product =====
abstract class Product {
    protected int id;
    protected String name;
    protected double price;
    protected int stock;

    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public abstract void displayDetails();

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void reduceStock(int qty) {
        if (qty <= stock) stock -= qty;
        else System.out.println("Not enough stock for " + name);
    }
}

// ===== Electronics Subclass =====
class Electronics extends Product {
    private String brand;
    private int warrantyMonths;

    public Electronics(int id, String name, double price, int stock, String brand, int warrantyMonths) {
        super(id, name, price, stock);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public void displayDetails() {
        System.out.println("[" + id + "] " + name + " - ₹" + price + " | Brand: " + brand + ", Warranty: " + warrantyMonths + " months | Stock: " + stock);
    }
}

// ===== Clothing Subclass =====
class Clothing extends Product {
    private String size;
    private String material;

    public Clothing(int id, String name, double price, int stock, String size, String material) {
        super(id, name, price, stock);
        this.size = size;
        this.material = material;
    }

    @Override
    public void displayDetails() {
        System.out.println("[" + id + "] " + name + " - ₹" + price + " | Size: " + size + ", Material: " + material + " | Stock: " + stock);
    }
}

// ===== Book Subclass =====
class Book extends Product {
    private String author;
    private String isbn;

    public Book(int id, String name, double price, int stock, String author, String isbn) {
        super(id, name, price, stock);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public void displayDetails() {
        System.out.println("[" + id + "] " + name + " - ₹" + price + " | Author: " + author + ", ISBN: " + isbn + " | Stock: " + stock);
    }
}

// ===== Shopping Cart Class =====
class ShoppingCart {
    private Map<Product, Integer> cartItems = new LinkedHashMap<>();

    public void addProduct(Product product, int qty) {
        if (product.getStock() >= qty) {
            cartItems.put(product, cartItems.getOrDefault(product, 0) + qty);
            product.reduceStock(qty);
            System.out.println(qty + " x " + product.getName() + " added to cart.");
        } else {
            System.out.println("❌ Not enough stock for " + product.getName());
        }
    }

    public void viewCart() {
        double total = 0;
        System.out.println("\n🛒 --- Your Shopping Cart ---");
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }
        for (Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            double subtotal = p.getPrice() * qty;
            total += subtotal;
            System.out.println(p.getName() + " x" + qty + " = ₹" + subtotal);
        }
        System.out.println("Total Amount: ₹" + total);
    }

    public void checkout() {
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty! Add products first.");
            return;
        }
        System.out.println("\n✅ --- Checkout Summary ---");
        viewCart();
        System.out.println("Thank you for your purchase!");
        cartItems.clear();
    }
}

// ===== Main Class =====
public class EcommerceSystem {
    private static final Scanner sc = new Scanner(System.in);
    private static final List<Product> catalog = new ArrayList<>();

    public static void main(String[] args) {
        initializeCatalog();
        ShoppingCart cart = new ShoppingCart();

        while (true) {
            System.out.println("\n===== E-COMMERCE MENU =====");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> viewProducts();
                case 2 -> addToCart(cart);
                case 3 -> cart.viewCart();
                case 4 -> cart.checkout();
                case 5 -> {
                    System.out.println("👋 Thank you for visiting our store!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }

    // ===== Initialize Product Catalog =====
    private static void initializeCatalog() {
        // Electronics (4)
        catalog.add(new Electronics(1, "Smartphone", 25000, 10, "Samsung", 12));
        catalog.add(new Electronics(2, "Laptop", 65000, 5, "HP", 24));
        catalog.add(new Electronics(3, "Smartwatch", 5999, 8, "Boat", 12));
        catalog.add(new Electronics(4, "Bluetooth Speaker", 2499, 15, "JBL", 18));

        // Clothing (4)
        catalog.add(new Clothing(5, "Cotton T-Shirt", 499, 20, "L", "Cotton"));
        catalog.add(new Clothing(6, "Denim Jacket", 1499, 10, "M", "Denim"));
        catalog.add(new Clothing(7, "Formal Shirt", 899, 12, "L", "Polyester"));
        catalog.add(new Clothing(8, "Summer Dress", 1299, 8, "S", "Silk"));

        // Books (4)
        catalog.add(new Book(9, "Clean Code", 799, 6, "Robert C. Martin", "9780132350884"));
        catalog.add(new Book(10, "Effective Java", 999, 5, "Joshua Bloch", "9780134685991"));
        catalog.add(new Book(11, "The Pragmatic Programmer", 899, 4, "Andrew Hunt", "9780201616224"));
        catalog.add(new Book(12, "Design Patterns", 1099, 3, "Erich Gamma", "9780201633610"));
    }

    private static void viewProducts() {
        System.out.println("\n📦 === Product Catalog ===");
        for (Product p : catalog) {
            p.displayDetails();
        }
    }

    private static void addToCart(ShoppingCart cart) {
        viewProducts();
        System.out.print("Enter product ID to add: ");
        int id = sc.nextInt();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        for (Product p : catalog) {
            if (p.getId() == id) {
                cart.addProduct(p, qty);
                return;
            }
        }
        System.out.println("❌ Product not found!");
    }
}
