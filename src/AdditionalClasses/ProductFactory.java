package AdditionalClasses;

import CoreProductStructure.InventoryManager;
import ProductCategories.*;

public class ProductFactory {
    public static InventoryManager createProduct(String category, String productId, String productName, double price, int quantity, String supplierName, String storageLocation, Object extraField) {
        switch (category.toLowerCase()) {
            case "food":
                return new FoodProduct(productId, productName, price, quantity, supplierName, storageLocation, (String) extraField);
            case "beverage":
                return new BeverageProduct(productId, productName, price, quantity, supplierName, storageLocation, (Boolean) extraField);
            case "cleaning":
                return new CleaningProduct(productId, productName, price, quantity, supplierName, storageLocation, (Boolean) extraField);
            case "clothing":
                return new ClothingProduct(productId, productName, price, quantity, supplierName, storageLocation, (String) extraField);
            case "electronics":
                return new ElectronicProduct(productId, productName, price, quantity, supplierName, storageLocation, (Integer) extraField);
            case "personalcare":
                return new PersonalCareProduct(productId, productName, price, quantity, supplierName, storageLocation, (String) extraField);
            default:
                throw new IllegalArgumentException("Invalid category: " + category);
        }
    }
}
