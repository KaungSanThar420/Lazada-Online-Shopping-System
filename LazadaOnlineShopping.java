import java.util.Scanner;

import javax.swing.*;

public class LazadaOnlineShopping {

    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Welcome to Lazada Online Shopping!");
        boolean loggedIn = false;

        // Loop until the user successfully logs in or signs up
        while (!loggedIn) {
            String[] loginOptions = {"Login", "Sign Up", "Exit"};
            int loginChoice = JOptionPane.showOptionDialog(null, "Welcome to Lazada\nSelect an option:", "Login or Sign Up",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, loginOptions, loginOptions[0]);

            switch (loginChoice) {
                case 0:
                    loggedIn = login();
                    break;
                case 1:
                    signUp();
                    break;
                case 2:
                    // Exit the program
                    JOptionPane.showMessageDialog(null, "Thank you for shopping with us!");
                    return;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid choice. Please try again.");
            }
        }

        JOptionPane.showMessageDialog(null, "Welcome, " + usernames[userCount - 1] + "!");

        boolean shopping = true;
        // Main shopping loop
        while (shopping) {
            String[] options = {"View Products", "View Cart", "View Profile", "Checkout", "Cancel Order", "Exit"};
            int choice = JOptionPane.showOptionDialog(null, "Select an option:", "Main Menu",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            switch (choice) {
                case 0:
                    // View product categories and add products to cart
                    cartItemCount = viewCategories();
                    break;
                case 1:
                    viewCart();
                    break;
                case 2:
                    viewProfile();
                    break;
                case 3:
                    checkout();
                    cartItemCount = 0; // Clear the cart after checkout
                    break;
                case 4:
                    cancelOrder();
                    break;
                case 5:
                    shopping = false;
                    JOptionPane.showMessageDialog(null, "Thank you for shopping with us!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid choice. Please try again.");
            }
        }
    }

    // Method to handle user login
    private static boolean login() {
        while (true) {
            String username = JOptionPane.showInputDialog("Enter username:");
            if (username == null) {
                JOptionPane.showMessageDialog(null, "Thank you for shopping with us!");
                return false;
            }

            String password = JOptionPane.showInputDialog("Enter password:");
            if (password == null) {
                JOptionPane.showMessageDialog(null, "Thank you for shopping with us!");
                return false;
            }

            // Check against registered usernames and passwords
            for (int i = 0; i < userCount; i++) {
                if (username.equals(usernames[i]) && password.equals(passwords[i])) {
                    JOptionPane.showMessageDialog(null, "Login successful!");
                    return true;
                }
            }

            JOptionPane.showMessageDialog(null, "Invalid username or password. Please try again.");
        }
    }

    // Method to handle user sign up
    private static void signUp() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter new username: ");
        String username = scanner.nextLine();

        System.out.print("Enter new password: ");
        String password = scanner.nextLine();

        System.out.print("Enter Gmail: ");
        String email = scanner.nextLine();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        System.out.print("Enter Phone Number: ");
        String phoneNumber = scanner.nextLine();

        // Store user details
        fullnames[userCount] = fullName;
        usernames[userCount] = username;
        passwords[userCount] = password;
        emails[userCount] = email;
        addresses[userCount] = address;
        phoneNumbers[userCount] = phoneNumber;
        userCount++;

        System.out.println("Account created successfully!");
        
        scanner.close();
    }

    // Method to view product categories and select products
    private static int viewCategories() {
        String[] categories = {"Electronics", "Food", "Clothing", "Beauty", "Home Appliances"};
        int categoryChoice = JOptionPane.showOptionDialog(null, "Select a category:", "Categories",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, categories, categories[0]);

        switch (categoryChoice) {
            case 0:
                return viewProducts(electronics, electronicPrices, electronicQuantities);
            case 1:
                return viewProducts(food, foodPrices, foodQuantities);
            case 2:
                return viewProducts(clothing, clothingPrices, clothingQuantities);
            case 3:
                return viewProducts(beauty, beautyPrices, beautyQuantities);
            case 4:
                return viewProducts(homeAppliances, homeAppliancePrices, homeApplianceQuantities);
            default:
                JOptionPane.showMessageDialog(null, "Invalid choice. Please try again.");
                return cartItemCount;
        }
    }

    // Method to view products in a category and add them to the cart
    private static int viewProducts(String[] products, int[] prices, int[] quantities) {
        String productList = "";
        for (int i = 0; i < products.length; i++) {
            productList += (i + 1) + ". " + products[i] + " - Price: " + prices[i] + " Baht - Quantity: " + quantities[i] + "\n";
        }

        while (true) {
            String input = JOptionPane.showInputDialog("Available products:\n" + productList + "\nEnter product number to add to cart or 0 to go back:");

            if (input == null) {
                JOptionPane.showMessageDialog(null, "No product selected. Returning to main menu.");
                return cartItemCount;
            }

            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Input cannot be empty. Please enter a valid product number.");
                continue;
            }

            boolean isNumeric = true;
            for (int i = 0; i < input.length(); i++) {
                if (!Character.isDigit(input.charAt(i))) {
                    isNumeric = false;
                    break;
                }
            }

            if (!isNumeric) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid product number.");
                continue;
            }

            int productNumber = Integer.parseInt(input);

            if (productNumber == 0) {
                return cartItemCount;
            } else if (productNumber > 0 && productNumber <= products.length) {
                int availableQuantity = quantities[productNumber - 1];

                String quantityInput = JOptionPane.showInputDialog("Enter quantity (available: " + availableQuantity + "):");

                if (quantityInput == null) {
                    JOptionPane.showMessageDialog(null, "No quantity entered. Returning to main menu.");
                    return cartItemCount;
                }

                if (quantityInput.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Quantity cannot be empty.");
                    continue;
                    }

                    boolean isNumeric1 = true;
                    for (int i = 0; i < quantityInput.length(); i++) {
                        if (!Character.isDigit(quantityInput.charAt(i))) {
                            isNumeric1 = false;
                            break;
                        }
                    }

                    if (!isNumeric1) {
                        JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid quantity.");
                        continue;
                    }

                    int quantity = Integer.parseInt(quantityInput);
                    // Check if quantity is valid
                    if (quantity <= 0 || quantity > availableQuantity) {
                        JOptionPane.showMessageDialog(null, "Invalid quantity. Please enter a valid quantity.");
                        continue;
                    }

                    // Add selected product to cart
                    cartItems[cartItemCount] = products[productNumber - 1];
                    cartQuantities[cartItemCount] = quantity;
                    cartItemCount++;

                    JOptionPane.showMessageDialog(null, quantity + " " + products[productNumber - 1] + " has been added to your cart.");
                    // Update available quantity
                    quantities[productNumber - 1] -= quantity;

                    return cartItemCount;
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid product number. Please enter a valid product number.");
                }
            }
        }

        // Method to view and manage the shopping cart
 // Method to view and manage the shopping cart
    private static void viewCart() {
        if (cartItemCount == 0) {
            JOptionPane.showMessageDialog(null, "Your cart is empty.");
        } else {
            String cartDetails = "Your Cart:\n";
            int totalAmount = 0;
            
            for (int i = 0; i < cartItemCount; i++) {
                int itemPrice = getItemPrice(cartItems[i]);
                int totalPriceForItem = itemPrice * cartQuantities[i];
                
                cartDetails += (i + 1) + ". " + cartItems[i] + " - Quantity: " + cartQuantities[i] + " - Price per unit: " + itemPrice + " Baht - Total Price: " + totalPriceForItem + " Baht\n";
                totalAmount += totalPriceForItem;
            }
            
            cartDetails += "\nTotal Amount Payable: " + totalAmount + " Baht\n";
            
            JOptionPane.showMessageDialog(null, cartDetails);
        }
    }


        // Method to view user profile
        private static void viewProfile() {
            String profileDetails = "👤 Username: " + usernames[userCount - 1] + "\n";
            profileDetails += "✉ Email: " + emails[userCount - 1] + "\n";
            profileDetails += "🏨 Address: " + addresses[userCount - 1] + "\n";
            profileDetails += "📞 Phone Number: " + phoneNumbers[userCount - 1] + "\n";

            JOptionPane.showMessageDialog(null, profileDetails, "Profile Details", JOptionPane.INFORMATION_MESSAGE);
        }

        // Method to handle checkout process
     // Method to handle checkout process
        private static void checkout() {
            if (cartItemCount == 0) {
                JOptionPane.showMessageDialog(null, "Your cart is empty. Please add items to proceed.");
                return;
            }

            int totalAmount = 0;
            String checkoutDetails = "Items in Your Cart:\n";
            for (int i = 0; i < cartItemCount; i++) {
                int itemPrice = getItemPrice(cartItems[i]);
                checkoutDetails += (i + 1) + ". " + cartItems[i] + " - Quantity: " + cartQuantities[i] + " - Price per unit: " + itemPrice + " Baht\n";
                totalAmount += itemPrice * cartQuantities[i];
            }

            // Apply any promotions here if implemented

            checkoutDetails += "\nTotal Amount Payable: " + totalAmount + " Baht\n\n";

            // Payment options
            String[] paymentOptions = {"Visa", "Cash on Delivery"};
            int paymentChoice = JOptionPane.showOptionDialog(null, checkoutDetails + "Select Payment Method:", "Payment Options",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, paymentOptions, paymentOptions[0]);

            switch (paymentChoice) {
                case 0: // Visa payment
                    String visaCardNumber = JOptionPane.showInputDialog("Enter Visa Card Number:");
                    if (visaCardNumber == null) {
                        JOptionPane.showMessageDialog(null, "Payment canceled. Returning to main menu.");
                        return;
                    }

                    String visaCVV = JOptionPane.showInputDialog("Enter CVV Number:");
                    if (visaCVV == null) {
                        JOptionPane.showMessageDialog(null, "Payment canceled. Returning to main menu.");
                        return;
                    }

                    // Process Visa payment (dummy check)
                    boolean visaPaymentSuccess = processVisaPayment(visaCardNumber, visaCVV, totalAmount);
                    if (visaPaymentSuccess) {
                        JOptionPane.showMessageDialog(null, "Payment successful via Visa. Thank you for shopping with us!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Visa payment failed. Please try again or choose another payment method.");
                    }
                    break;
                case 1: // Cash on Delivery
                    JOptionPane.showMessageDialog(null, "Payment will be collected in cash upon delivery. Thank you for shopping with us!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid payment option. Please try again.");
            }

            // Clear the cart after successful checkout
            cartItemCount = 0;
        }

        private static boolean processVisaPayment(String cardNumber, String cvv, int amount) {
            // Dummy logic: Assume payment is successful
            return true;
        }


        // Method to get the price of an item
        private static int getItemPrice(String item) {
            switch (item) {
                case "Laptop":
                    return 50000;
                case "Smartphone":
                    return 40000;
                case "Headphones":
                    return 10000;
                case "Bread":
                    return 40;
                case "Milk":
                    return 85;
                case "Eggs":
                    return 60;
                case "T-shirt":
                    return 200;
                case "Jeans":
                    return 300;
                case "Jacket":
                    return 500;
                case "Lipstick":
                    return 1000;
                case "Foundation":
                    return 1500;
                case "Mascara":
                    return 500;
                case "Vacuum Cleaner":
                    return 3000;
                case "Microwave Oven":
                    return 2000;
                case "Air Cooler":
                    return 5000;
                default:
                    return 0;
            }
        }

        // Method to cancel the order
        private static void cancelOrder() {
            if (cartItemCount == 0) {
                JOptionPane.showMessageDialog(null, "Your cart is already empty.");
            } else {
                int choice = JOptionPane.showConfirmDialog(null, "Are you sure you want to cancel the order?", "Cancel Order",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                if (choice == JOptionPane.YES_OPTION) {
                    cartItemCount = 0;
                    JOptionPane.showMessageDialog(null, "Order canceled. Your cart is now empty.");
                } else {
                    JOptionPane.showMessageDialog(null, "Order cancellation canceled. Returning to main menu.");
                }
            }
        }
        
     // Arrays of product names, prices, and quantities for different categories
        private static String[] electronics = {"Laptop", "Smartphone", "Headphones"};
        private static int[] electronicPrices = {50000, 40000, 10000};
        private static int[] electronicQuantities = {10, 15, 30};

        private static String[] food = {"Bread", "Milk", "Eggs"};
        private static int[] foodPrices = {40, 85, 60};
        private static int[] foodQuantities = {50, 100, 200};

        private static String[] clothing = {"T-shirt", "Jeans", "Jacket"};
        private static int[] clothingPrices = {200, 300, 500};
        private static int[] clothingQuantities = {25, 20, 15};

        private static String[] beauty = {"Lipstick", "Foundation", "Mascara"};
        private static int[] beautyPrices = {1000, 1500, 500};
        private static int[] beautyQuantities = {40, 30, 35};

        private static String[] homeAppliances = {"Vacuum Cleaner", "Microwave Oven", "Air Cooler"};
        private static int[] homeAppliancePrices = {3000, 2000, 5000};
        private static int[] homeApplianceQuantities = {10, 20, 5};

        // Arrays to store user details
        private static String[] fullnames = new String[10];
        private static String[] usernames = new String[10];
        private static String[] passwords = new String[10];
        private static String[] emails = new String[10];
        private static String[] addresses = new String[10];
        private static String[] phoneNumbers = new String[10];
        private static int userCount = 0;

        // Shopping cart variables
        private static String[] cartItems = new String[10];
        private static int[] cartQuantities = new int[10];
        private static int cartItemCount = 0;
    }

