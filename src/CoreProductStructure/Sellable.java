package CoreProductStructure;
public interface Sellable {
    void processSale(int Quantity);
    double calculateFinalPrice(int quantity);
    void printReceipt(int Quantity);
    
}
