package CoreProductStructure;
public class InventoryManager extends Product implements Sellable {
    private String supplierName;
    private String storageLocation;

    public InventoryManager(){}
    public InventoryManager(String ProductId,String ProductName,double Price,int Quantity,String Category, String supplierName,String storageLocation){
        super(ProductId,ProductName,Price,Quantity,Category);
        this.storageLocation=storageLocation;
        this.supplierName=supplierName;
    }
    @Override
    public double calculateDiscount(){
        return getPrice()*0.1;
    }
    @Override
    public double applyTax(){
        return getPrice()*0.18;
    }
    @Override
    public boolean checkAvailability(int qty){
        return getQuantity()>=qty;
    }
    @Override
    public double calculateTotalValue(){
        return getPrice() * getQuantity();
    }
    @Override
    public void updateStock(int qty){
        setQuantity(getQuantity()-qty);
    }
    @Override
    public  boolean validateProduct(){
        return getPrice()>0 && getQuantity()>=0;
    }
    @Override
    public void generateReport(){
        System.out.println("Report: "+ toString());
    }
    @Override
    public String getCategoryDescription(){
        return "General Inventory Product";
    }

    //Interface Methods
    
    
    @Override
    public void processSale(int Quantity){
        if (checkAvailability(Quantity)){
            updateStock(Quantity);printReceipt(Quantity);
        }else{
            System.out.println("No enough products in the Stock");
        }
    }
    @Override
    public double calculateFinalPrice(int Quantity){
        double total=getPrice()*Quantity;
        return total-calculateDiscount()+applyTax();
    }

    @Override
    public void printReceipt(int Quantity){
        System.out.println("Receipt: "+getProductName()+ "X" +Quantity+ " = "+ calculateFinalPrice(Quantity));
    }
    @Override
    public String toString(){
        return super.toString()+"\nSupplier: "+ supplierName+ "\nLocation: "+storageLocation;   
     }
}
