package ProductCategories;
import CoreProductStructure.InventoryManager;
public class BeverageProduct extends InventoryManager {
    private boolean isAlcoholic;

    public BeverageProduct(String ProductId,String ProductName,double Price,int Quantity,String supplierName,String storageLocation,boolean isAlcoholic){
        super(ProductId,ProductName,Price,Quantity,"Beverage",supplierName,storageLocation);
        
        this.isAlcoholic=isAlcoholic;
    }
    @Override
    public double calculateDiscount(){
        return isAlcoholic ? getPrice() *0.05 :getPrice()*0.15;
    }

    @Override
    public double applyTax(){
        return isAlcoholic? getPrice()*0.30 : getPrice() *0.18;
    }
    @Override
    public String getCategoryDescription(){
        return isAlcoholic? "Alcoholic Beverage ":" Non-alcoholic Beverage";
    }

    @Override
    public String toString(){
        return super.toString() + "\nAlcoholic: "+isAlcoholic;
    }
}
