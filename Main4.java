
import java.util.ArrayList;

class MenuItem {
    int itemId;
    String name;
    double price;

    MenuItem(int itemId, String name, double price) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
    }
}

class Customer {
    int customerId;
    String name;

    Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }
}

class Order {
    Customer customer;
    ArrayList<MenuItem> items = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    void addItem(MenuItem item) {
        items.add(item);
        System.out.println(item.name + " added to order");
    }

    void displayBill() {
        double total = 0;

        System.out.println("\nCustomer: " + customer.name);
        System.out.println("Ordered Items:");

        for (MenuItem item : items) {
            System.out.println(item.name + " - " + item.price);
            total = total + item.price;
        }

        double discount = 0;

        if (total >= 500) {
            discount = total * 0.10;
        }

        System.out.println("Total: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + (total - discount));
    }
}

class Restaurant {
    ArrayList<MenuItem> menu = new ArrayList<>();

    void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    void displayMenu() {
        for (MenuItem item : menu) {
            System.out.println(item.itemId + " " +
                               item.name + " " + item.price);
        }
    }
}

public class Main4 {
    public static void main(String[] args) {
        Restaurant r = new Restaurant();

        MenuItem m1 = new MenuItem(1, "Pizza", 300);
        MenuItem m2 = new MenuItem(2, "Burger", 200);
        MenuItem m3 = new MenuItem(3, "Juice", 100);

        r.addMenuItem(m1);
        r.addMenuItem(m2);
        r.addMenuItem(m3);

        System.out.println("Restaurant Menu");
        r.displayMenu();

        Customer c = new Customer(101, "Teju");
        Order order = new Order(c);

        order.addItem(m1);
        order.addItem(m2);
        order.addItem(m3);

        order.displayBill();
    }
}
