package AdditionalClasses;
import CoreProductStructure.Product;

public class Order {
    private String orderId;
    private Product product;
    private int quantity;
    private double totalPrice;

    public Order() {}

    public Order(String orderId,Product product,int quantity){
        this.orderId=orderId;
        this.product=product;
        this.quantity=quantity;
        this.totalPrice=calculateTotalPrice();
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public double calculateTotalPrice(){
        return product.getPrice()*quantity;
    }
    @Override
    public String toString(){
        return "Order ID: "+orderId +"\nProduct: "+product.getProductName() +"\nQUANTITY: "+quantity + " \nTOTAL: "+ totalPrice+" rfw";
    }
}
