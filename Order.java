package edu.ecommerce;

public class Order {
    private String orderId;
    private String customerName;

    public class OrderItem {
        private String productName;
        private double price;
        private int quantity;

        public OrderItem(String productName, double price, int quantity) {
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public double getSubtotal() {
            return price * quantity;
        }

        public void tampil() {
            System.out.println(productName + " x" + quantity + " = " + getSubtotal());
        }
    }

    public double hitungTotal(OrderItem[] items) {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void tampilkanRincian(OrderItem[] items) {
        for (OrderItem item : items) {
            item.tampil();
        }
        System.out.println("Total: " + hitungTotal(items));
    }
}