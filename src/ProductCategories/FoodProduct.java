package ProductCategories;
import CoreProductStructure.InventoryManager;
public class FoodProduct extends InventoryManager{
    private String expiryDate;

    public FoodProduct(String ProductId,String ProductName,double Price,int Quantity,String supplierName,String storageLocation,String expiryDate){
        super(ProductId,ProductName,Price,Quantity,"Food",supplierName,storageLocation);
        
        this.expiryDate=expiryDate;
    }
    @Override
    public double calculateDiscount(){
        return getPrice()*0.2;
    }

    @Override
    public boolean validateProduct(){
        return super.validateProduct() && expiryDate !=null;
    }
    @Override
    public String getCategoryDescription(){
        return "Perishable food item ";
    }

    @Override
    public String toString(){
        return super.toString() + "\nExpiry: "+expiryDate;
    }
}
