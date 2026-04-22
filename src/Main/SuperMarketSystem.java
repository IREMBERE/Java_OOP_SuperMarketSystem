package Main;

import java.util.Scanner;
import AdditionalClasses.*;
import CoreProductStructure.*;

public class SuperMarketSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String category = promptCategory(sc);
        String productId = promptProductId(sc);
        String productName = promptProductName(sc);
        double price = promptPrice(sc);
        int quantity = promptQuantity(sc);
        String supplierName = promptSupplierName(sc);
        String storageLocation = promptStorageLocation(sc);
        Object extraField = promptExtraField(sc, category);

        InventoryManager product = ProductFactory.createProduct(category, productId, productName, price, quantity, supplierName, storageLocation, extraField);

        String customerId = promptCustomerId(sc);
        String customerName = promptCustomerName(sc);
        String phone = promptPhone(sc);

        Customer customer = new Customer(customerId, customerName, phone);

        int orderQuantity = promptOrderQuantity(sc, product);

        product.processSale(orderQuantity);

        System.out.println("\n=== Product Details ===");
        System.out.println(product);
        System.out.println("Category Description: " + product.getCategoryDescription());

        System.out.println("\n=== Customer Details ===");
        System.out.println(customer);

        System.out.println("\n=== Order Summary ===");
        Order order = new Order("ORD001", product, orderQuantity);
        System.out.println(order);
        System.out.println("Final Price: "+ product.calculateFinalPrice(orderQuantity)+" rfw");

        sc.close();
    }

    private static String promptCategory(Scanner sc) {
        while (true) {
            System.out.println("Enter product category (food, beverage, cleaning, clothing, electronics, personalcare): ");
            String input = sc.nextLine();
            if (InputValidator.isValidString(input) && InputValidator.isValidCategory(input)) {
                return input.toLowerCase();
            }
            System.out.println("Invalid category. Please enter one of: food, beverage, cleaning, clothing, electronics, personalcare.");
        }
    }

    private static String promptProductId(Scanner sc) {
        while (true) {
            System.out.println("Enter product ID: ");
            String input = sc.nextLine();
            if (InputValidator.isValidString(input)) {
                return input;
            }
            System.out.println("Product ID cannot be empty.");
        }
    }

    private static String promptProductName(Scanner sc) {
        while (true) {
            System.out.println("Enter product name: ");
            String input = sc.nextLine();
            if (InputValidator.isValidString(input)) {
                return input;
            }
            System.out.println("Product name cannot be empty.");
        }
    }

    private static double promptPrice(Scanner sc) {
        while (true) {
            System.out.println("Enter product price: ");
            String input = sc.nextLine();
            if (!InputValidator.isValidString(input)) {
                System.out.println("Price cannot be empty.");
                continue;
            }
            if (!InputValidator.isValidDouble(input)) {
                System.out.println("Invalid number format for price.");
                continue;
            }
            double value = Double.parseDouble(input);
            if (InputValidator.isValidPositiveDouble(value)) {
                return value;
            }
            System.out.println("Price must be positive.");
        }
    }

    private static int promptQuantity(Scanner sc) {
        while (true) {
            System.out.println("Enter product quantity: ");
            String input = sc.nextLine();
            if (!InputValidator.isValidString(input)) {
                System.out.println("Quantity cannot be empty.");
                continue;
            }
            if (!InputValidator.isValidInt(input)) {
                System.out.println("Invalid number format for quantity.");
                continue;
            }
            int value = Integer.parseInt(input);
            if (InputValidator.isValidPositiveInt(value)) {
                return value;
            }
            System.out.println("Quantity must be positive.");
        }
    }

    private static String promptSupplierName(Scanner sc) {
        while (true) {
            System.out.println("Enter supplier name: ");
            String input = sc.nextLine();
            if (InputValidator.isValidString(input)) {
                return input;
            }
            System.out.println("Supplier name cannot be empty.");
        }
    }

    private static String promptStorageLocation(Scanner sc) {
        while (true) {
            System.out.println("Enter storage location: ");
            String input = sc.nextLine();
            if (InputValidator.isValidString(input)) {
                return input;
            }
            System.out.println("Storage location cannot be empty.");
        }
    }

    private static Object promptExtraField(Scanner sc, String category) {
        switch (category) {
            case "food":
                while (true) {
                     System.out.println("Enter expiry date (YYYY-MM-DD): ");
                     String input = sc.nextLine();
                    if (InputValidator.isValidExpiryDate(input)) {
                    return input;
                   }
                  System.out.println("Invalid expiry date. Please use format YYYY-MM-DD.");
                }
            case "beverage":
                while (true) {
                    System.out.println("Is it alcoholic? (yes/no): ");
                    String input = sc.nextLine();
                    if (InputValidator.isValidBoolean(input)) {
                        return InputValidator.toBoolean(input);
                    }
                    System.out.println("Please enter yes or no.");
                }
            case "cleaning":
                while (true) {
                    System.out.println("Is it toxic? (yes/no): ");
                    String input = sc.nextLine();
                    if (InputValidator.isValidBoolean(input)) {
                        return InputValidator.toBoolean(input);
                    }
                    System.out.println("Please enter yes or no.");
                }
            case "clothing":
                while (true) {
                    System.out.println("Enter size: ");
                    String input = sc.nextLine();
                    if (InputValidator.isValidString(input)) {
                        return input;
                    }
                    System.out.println("Size cannot be empty.");
                }
            case "electronics":
                while (true) {
                    System.out.println("Enter warranty months: ");
                    String input = sc.nextLine();
                    if (!InputValidator.isValidString(input)) {
                        System.out.println("Warranty months cannot be empty.");
                        continue;
                    }
                    if (!InputValidator.isValidInt(input)) {
                        System.out.println("Invalid number format for warranty months.");
                        continue;
                    }
                    int value = Integer.parseInt(input);
                    if (InputValidator.isValidPositiveInt(value)) {
                        return value;
                    }
                    System.out.println("Warranty months must be positive.");
                }
            case "personalcare":
                while (true) {
                    System.out.println("Enter skin type: ");
                    String input = sc.nextLine();
                    if (InputValidator.isValidString(input)) {
                        return input;
                    }
                    System.out.println("Skin type cannot be empty.");
                }
            default:
                return null;
        }
    }

    private static String promptCustomerId(Scanner sc) {
        while (true) {
            System.out.println("Enter customer ID: ");
            String input = sc.nextLine();
            if (InputValidator.isValidString(input)) {
                return input;
            }
            System.out.println("Customer ID cannot be empty.");
        }
    }

    private static String promptCustomerName(Scanner sc) {
        while (true) {
            System.out.println("Enter customer name: ");
            String input = sc.nextLine();
            if (InputValidator.isValidString(input)) {
                return input;
            }
            System.out.println("Customer name cannot be empty.");
        }
    }

    private static String promptPhone(Scanner sc) {
        while (true) {
            System.out.println("Enter customer phone (10 digits): ");
            String input = sc.nextLine();
            if (InputValidator.isValidPhone(input)) {
                return input;
            }
            System.out.println("Phone must be exactly 10 digits.");
        }
    }

    private static int promptOrderQuantity(Scanner sc, InventoryManager product) {
        while (true) {
            System.out.println("Enter order quantity: ");
            String input = sc.nextLine();
            if (!InputValidator.isValidString(input)) {
                System.out.println("Order quantity cannot be empty.");
                continue;
            }
            if (!InputValidator.isValidInt(input)) {
                System.out.println("Invalid number format for order quantity.");
                continue;
            }
            int value = Integer.parseInt(input);
            if (InputValidator.isValidPositiveInt(value) && product.checkAvailability(value)) {
                return value;
            }
            if (!InputValidator.isValidPositiveInt(value)) {
                System.out.println("Order quantity must be positive.");
            } else {
                System.out.println("Not enough stock. Available: " + product.getQuantity());
            }
        }
    }
}
