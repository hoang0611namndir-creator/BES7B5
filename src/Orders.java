public class Orders {
    public int orderId;
    public Customers customers;
    public double total;

    public Orders() {
    }

    public Orders(double total, Customers customers, int orderId) {
        this.total = total;
        this.customers = customers;
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getTotal() {
        return total;
    }

    public Customers getCustomers() {
        return customers;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void setCustomers(Customers customers) {
        this.customers = customers;
    }

    public void printOrders() {
        System.out.println("Orders{" +
                "orderId=" + orderId +
                ", customers=" + customers +
                ", total=" + total +
                '}');
    }
}
