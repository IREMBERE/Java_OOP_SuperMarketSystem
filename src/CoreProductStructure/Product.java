package CoreProductStructure;
public abstract class Product {
    private String ProductId;
    private String ProductName;
    private double Price;
    private int Quantity;
    private String Category;

    public Product(){}

    public Product(String ProductId,String ProductName,double Price,int Quantity,String Category){
        this.ProductId=ProductId;
        this.ProductName=ProductName;
        this.Price=Price;
        this.Quantity=Quantity;
        this.Category=Category;
        
    }
    public String getProductId(){return ProductId;}
    public void setProductId(String ProductId){this.ProductId=ProductId;}

    public String getProductName(){return ProductName;}
    public void setProductName(String ProductName){this.ProductName=ProductName;}

    public double getPrice(){return Price;}
    public void setPrice(double Price){this.Price=Price;}

    public int getQuantity(){return Quantity;}
    public void setQuantity(int Quantity){this.Quantity=Quantity;}

    public String getCategory(){return Category;}
    public void setCategory(String Category){this.Category=Category;}
    

    public abstract double calculateDiscount();
    public abstract double applyTax();
    public abstract boolean checkAvailability(int qty);
    public abstract double calculateTotalValue();
    public abstract void updateStock(int qty);
    public abstract boolean validateProduct();
    public abstract void generateReport();
    public abstract String getCategoryDescription();

    @Override
    public String toString(){
        return "ID: " + ProductId + "\n Name: "+ ProductName+ "\n Price: "+Price+" rfw"+"\n Quantity: "+Quantity+ "\n Category: "+Category;
    }
    
}
