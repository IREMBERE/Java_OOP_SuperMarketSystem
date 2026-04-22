package ProductCategories;
import CoreProductStructure.InventoryManager;
public class CleaningProduct extends InventoryManager {
    private boolean isToxic;

    public CleaningProduct(String ProductId,String ProductName,double Price,int Quantity,String supplierName,String storageLocation,boolean isToxic){
        super(ProductId,ProductName,Price,Quantity,"Cleaning",supplierName,storageLocation);
        
        this.isToxic=isToxic;
    }
    @Override
    public double applyTax(){
        return isToxic ? getPrice()*0.22 : getPrice() * 0.15;
    }

    @Override
    public boolean validateProduct(){
        return super.validateProduct();
    }
    @Override
    public String getCategoryDescription(){
        return isToxic? "Hazardous Cleaning Product ": " Safe Cleaning Product";
    }

    @Override
    public String toString(){
        return super.toString() + "\nToxic: "+isToxic;
    }
}

    

