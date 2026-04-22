package ProductCategories;
import CoreProductStructure.InventoryManager;
public class PersonalCareProduct extends InventoryManager {
private String skinType;

    public PersonalCareProduct(String ProductId,String ProductName,double Price,int Quantity,String supplierName,String storageLocation,String skinType){
        super(ProductId,ProductName,Price,Quantity,"PersonalCare",supplierName,storageLocation);
        
        this.skinType=skinType;
    }
    @Override
    public double calculateDiscount(){
        return getPrice()*0.10;
    }

    @Override
    public boolean validateProduct(){
        return super.validateProduct() && skinType !=null && !skinType.isEmpty();
    }
    @Override
    public String getCategoryDescription(){
        return "Personal product for  "+ skinType + " skin";
    }

    @Override
    public String toString(){
        return super.toString() + "\nSkin Type: "+skinType;
    }
}

