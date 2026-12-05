import java.util.ArrayList;

public class Order {

    // Fields
    private int orderId;                          // Number that identifies the order
    private Customer customer;                    // Customer who made the order
    private ArrayList<FoodItem> orderedItems;     // Food that was ordered
    private ArrayList<Integer> orderedQuantities; // Quantity of each food (same index)
    private double totalAmount;                   // Total price of the order
    private String orderStatus;                   // Pending, Preparing, Ready or Completed

    // Constructor: runs when a new Order object is created
    public Order(int orderId, Customer customer, ArrayList<FoodItem> items,
                 ArrayList<Integer> quantities, double totalAmount) {
        this.orderId = orderId;
        this.customer = customer;

        // Make COPIES of the lists.
        // If the customer's cart is cleared later, the order keeps its items.
        orderedItems = new ArrayList<>(items);
        orderedQuantities = new ArrayList<>(quantities);

        this.totalAmount = totalAmount;

        // Every new order starts as Pending
        orderStatus = "Pending";
    }

    // Getter methods
    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<FoodItem> getOrderedItems() {
        return orderedItems;
    }

    public ArrayList<Integer> getOrderedQuantities() {
        return orderedQuantities;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    // Displays all information about the order
    public void displayOrderDetails() {
        System.out.println("===== ORDER DETAILS =====");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer ID: " + customer.getUserId());
        System.out.println("Customer Name: " + customer.getUserName());
        System.out.println("-------------------------");

        // The same index i is used for both lists
        for (int i = 0; i < orderedItems.size(); i++) {
            FoodItem item = orderedItems.get(i);
            int quantity = orderedQuantities.get(i);
            double subtotal = item.getPrice() * quantity;

            System.out.println(item.getFoodName() + " - PHP" + item.getPrice()
                    + " x " + quantity + " = PHP" + subtotal);
        }

        System.out.println("-------------------------");
        System.out.println("Total Amount: PHP" + totalAmount);
    }

    // Moves the order to the next status only.
    // Returns true if the status changed, or false if the change is not allowed.
    public boolean setOrderStatus(String newStatus) {
        if (orderStatus.equals("Pending") && "Preparing".equalsIgnoreCase(newStatus)) {
            orderStatus = "Preparing";
            return true;
        }

        if (orderStatus.equals("Preparing") && "Ready".equalsIgnoreCase(newStatus)) {
            orderStatus = "Ready";
            return true;
        }

        if (orderStatus.equals("Ready") && "Completed".equalsIgnoreCase(newStatus)) {
            orderStatus = "Completed";
            return true;
        }

        // Skipping, going back, or an unknown word
        return false;
    }

    // Displays the current status
    public void displayOrderStatus() {
        System.out.println("Order Status: " + orderStatus);
    }
}