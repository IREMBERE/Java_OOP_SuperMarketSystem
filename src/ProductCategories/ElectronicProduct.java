package ProductCategories;
import CoreProductStructure.InventoryManager;
public class ElectronicProduct extends InventoryManager {
    private int warrantyMonths;

    public ElectronicProduct(String ProductId,String ProductName,double Price,int Quantity,String supplierName,String storageLocation,int warrantyMonths){
        super(ProductId,ProductName,Price,Quantity,"Electronics",supplierName,storageLocation);
        
        this.warrantyMonths=warrantyMonths;
    }
    @Override
    public double applyTax(){
        return getPrice() * 0.25;
    }

    @Override
    public boolean validateProduct(){
        return super.validateProduct() && warrantyMonths>0;
    }
    @Override
    public String getCategoryDescription(){
        return "Electronic device with Warranty ";
    }

    @Override
    public String toString(){
        return super.toString() + "\nwarranty: "+ warrantyMonths +" months";
    }
}
