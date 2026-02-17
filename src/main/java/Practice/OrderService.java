package Practice;

public class OrderService {
    public void createOrder(String userEmail, String productName) {
        System.out.println("Creating order for user: " + userEmail + " and product: " + productName);
    }

    public void payOrder(long orderId) {
        System.out.println("Processing payment for order ID: " + orderId);
    }
}
