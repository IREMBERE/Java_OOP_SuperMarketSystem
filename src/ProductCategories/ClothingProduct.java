package ProductCategories;
import CoreProductStructure.InventoryManager;
public class ClothingProduct extends InventoryManager{
    private String size;

    public ClothingProduct(String ProductId,String ProductName,double Price,int Quantity,String supplierName,String storageLocation,String size){
        super(ProductId,ProductName,Price,Quantity,"Clothing",supplierName,storageLocation);
        
        this.size=size;
    }
    @Override
    public double calculateDiscount(){
        return getPrice()*0.25;
    }

    @Override
    public boolean validateProduct(){
        return super.validateProduct() && size !=null && !size.isEmpty();
    }
    @Override
    public String getCategoryDescription(){
        return "Clothing item (Size: )"+size+")";
    }

    @Override
    public String toString(){
        return super.toString() + "\nSize: " + size;
    }
}
