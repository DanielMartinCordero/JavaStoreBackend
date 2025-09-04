import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.ArrayList;  //import necessary methods

public class Main {
    public static void fproducts(ArrayList<String> products){ //Function which declares the products inside an ArrayList, could have the elements that I want.
        products.add("European apple");
        products.add("Milk");
        products.add("Water");
        products.add("ColeCoca");
        products.add("Cream cookies");
        products.add("Potato(minimum 1 kilogram)");
        products.add("Tomato(minimum 1 kilogram)");
    }
    public static void fprices(ArrayList<Double> prices){ //The prices of the products, each price must be in the same position in the ArrayList that the product which cost that
        prices.add(0.25);
        prices.add(0.50);
        prices.add(0.20);
        prices.add(1.20);
        prices.add(1.75);
        prices.add(0.45);
        prices.add(0.45);
    }
    public static void flist(ArrayList<String> products, ArrayList<Double> prices){ //show the list to user
        System.out.println("Here is our list of products!");
        for(int i=0; i<products.size(); i++ ){
            System.out.println((1+i)+"--"+products.get(i)+" -- "+prices.get(i)+"$ (price by unit/kilogram)");
        }
    }
    public static void fproductcart(ArrayList<Integer> productcart, Scanner sc, ArrayList<String> products){ //Add the product which the user want to purchase to the list through an ArrayList, verifying the exceptions
        while(true) {
            System.out.println("Write the number of the product to save it in the cart");
            try {
                int selection = sc.nextInt();
                sc.nextLine();
                selection--;
                if(selection >=0 && selection <products.size() && !productcart.contains(selection)) {
                    productcart.add(selection);
                }
                else if (productcart.contains(selection)){
                    System.out.println("The product that you have selected is already in the list, if you want to add more you could do that later");
                    continue;
                }
                else{
                    System.out.println("Please, write a number corresponding a product in the list");
                    continue;
                }
                break;
            }
            catch(InputMismatchException e){
                System.out.println("Please, write a valid number (the first number before of product name)");
                sc.nextLine();
                continue;
            }
        }
    }
    public static void fproductamount(ArrayList<Integer> amountcart, Scanner sc){ //Then the user adds the amount of the product which selected before, verifying that the number is higher than 0
        while(true) {
            System.out.println("What amount do you want?");
            try {
                int amount = sc.nextInt();
                sc.nextLine();
                if (amount >0) {
                    amountcart.add(amount);
                    break;
                }
                else{
                    System.out.println("Please, write a valid amount higher than 0");
                    continue;
                }
            } catch (InputMismatchException e) {
                System.out.println("Please, write a valid integer number (Kilograms just can be purchase in integer numbers; 1, 2...)");
                sc.nextLine();
                continue;
            }
        }
    }
    public static ArrayList<Double> fcartprices(ArrayList<Integer> productcart, ArrayList<Integer> amountcart, ArrayList<Double> prices ){ //Takes the prices of each product and multiplies it by the amount, giving the user the total price in each product
        ArrayList <Double> cartprices = new ArrayList<Double>();
        for(int i=0; i<productcart.size(); i++ ) {
            double index = prices.get(productcart.get(i));
            index = index * amountcart.get(i);
            cartprices.add(index);
        }
        return cartprices;
    }
    public static boolean fcontinue(Scanner sc, ArrayList<String> products, ArrayList<Integer> productcart, ArrayList<Integer> amountcart, ArrayList<Double> cartprices){ // Show a list with products, amount and prices. Then ask the user if he wants to buy another product
        while(true) {
            for (int i = 0; i < productcart.size(); i++) {
                System.out.println((1 + i) + "-- PRODUCT--> " + products.get(productcart.get(i)) + "-- AMOUNT-->" + amountcart.get(i)+"-- PRICE-->"+String.format("%.2f", cartprices.get(i))+"$");
            }
            System.out.println("This is your list at the moment, do you want to continue shopping? Answer with yes or no. (You could edit your list in the next step)");
            String shop = sc.nextLine();
            if (shop.equalsIgnoreCase("yes")) {
                System.out.println("Ok, returning to shopping...");
                return true;
            } else if (shop.equalsIgnoreCase("no")) {
                return false;
            } else {
                System.out.println("Please, answer with yes or no");
                continue;
            }
        }
    }
    public static double fsum(ArrayList<Double> cartprice){ //It does the sum to get the total price
        double sum = 0;
        for(int i=0; i<cartprice.size(); i++){
            sum+=cartprice.get(i);
        }
        return sum;
    }
    public static String freview(Scanner sc, ArrayList<String> products, ArrayList<Integer> productcart, ArrayList<Integer> amountcart, ArrayList<Double> cartprice, double sum){ // Gives the user a complete list and total price, giving the opportunity to change, delete, add, replace or change what he wants
        boolean loop = true;
        boolean loop1 = true;
        System.out.println("Here is a summary of your purchase!");
        for(int i=0; i<productcart.size(); i++) {
            System.out.println((1 + i) + "-- PRODUCT--> " + products.get(productcart.get(i)) + "-- AMOUNT-->" + amountcart.get(i) + "-- PRICE-->" + String.format("%.2f", cartprice.get(i))+"$");
        }
        System.out.println("TOTAL PRICE --> "+String.format("%.2f", sum)+"$");
        while(loop) {
            System.out.println("Do you want to cancel the purchase, edit or change something? Answer with yes or no.");
            String decision = sc.nextLine();
            if (decision.equalsIgnoreCase("yes")) {
                while(loop1) {
                    System.out.println("What do you want to change? (Product or amount) You can add another product writing add, if you want to cancel the purchase write 'cancel' to delete and exit");
                    String change = sc.nextLine();
                    if (change.equalsIgnoreCase("product")) {
                        return change;
                    } else if (change.equalsIgnoreCase("amount")) {
                        return change;
                    } else if (change.equalsIgnoreCase("cancel")) {
                        return change;
                    } else if (change.equalsIgnoreCase("add")){
                        return change;
                    } else {
                        System.out.println("Please, answer with product to change or delete a product, with amount to change the amount of a product, or cancel to cancel the purchase and exit");
                        continue;
                    }
                }
            } else if (decision.equalsIgnoreCase("no")) {
                boolean loop2 = true;
                while(loop2) {
                    System.out.println("You will buy that/those product/s, the purchase will be charged in the bank account associated. Are you sure? Answer with 'yes' to pay, or 'no' to cancel");
                    String purchase = sc.nextLine();
                    if (purchase.equalsIgnoreCase("yes")) {
                        System.out.println("Proceeding to complete the purchase...");
                        return decision;
                    } else if (purchase.equalsIgnoreCase("no")) {
                        loop2 = false;
                        continue;
                    } else {
                        System.out.println("Please, answer with yes or no");
                        continue;
                    }
                }
            } else {
                System.out.println("Please, answer with yes or no");
                continue;
            }
        }
        return "";
    }
    public static void fproductreview(Scanner sc, ArrayList<Integer> productcart, ArrayList<String> products, ArrayList<Double> prices, ArrayList<Integer> amountcart, ArrayList<Double> cartprice){ //If the user takes product, he can replace or delete a product, program replaces it with selection (index of product minus 1, because ArrayLists/Arrays work with index starting in 0) and add, with this 2 numbers program could use the method .set. Later it asks about amount of new product, using selection to change the correct element in the list and newamount for the new value that must change, program replace amount too. With loop for program change the price using add to find the correct price.
        int counter = 1;
        boolean loop = true;
        boolean loop1 = true;
        boolean loop2 = true;
        for(int i=0; i<productcart.size(); i++){
            System.out.println((i+1)+"-- "+products.get(productcart.get(i))+" with a price of "+prices.get(productcart.get(i))+"$");
            counter++;
        }
        while(loop) {
            System.out.println("Select the product that you want to change (number before of product name)");
            try {
                int selection = sc.nextInt();
                selection--;
                if(selection < productcart.size() && selection >=0) {
                    sc.nextLine();
                    System.out.println("Do you want to replace it or just delete?");
                    String replace = sc.nextLine();
                    if (replace.equalsIgnoreCase("replace")) {
                        for (int n = 0; n < products.size(); n++) {
                            System.out.println((1 + n) + "--" + products.get(n) + "-- PRICE-->" + prices.get(n) + "$");
                        }
                        while (loop1) {
                            System.out.println("Which product do you want to add? Write -1 to doesn't add other product");
                            int add = sc.nextInt();
                            add--;
                            sc.nextLine();
                            if (add == -1) {
                                System.out.println("Ok, coming back to summary...");
                                loop = false;
                                loop1 = false;
                            } else if (add >= 0 && add < products.size()) {
                                productcart.set(selection, add);
                                while (loop2) {
                                    System.out.println("What amount do you want to purchase?");
                                    try {
                                        int amountadd = sc.nextInt();
                                        sc.nextLine();
                                        if (amountadd > 0) {
                                            amountcart.set(selection, amountadd);
                                            for (int j = 0; j < prices.size(); j++) {
                                                if (add == j) {
                                                    double newprice = prices.get(j) * amountadd;
                                                    cartprice.set(selection, newprice);
                                                }
                                            }
                                            loop = false;
                                            loop1 = false;
                                            loop2 = false;
                                        } else {
                                            System.out.println("Please, write a valid number higher than 0, you could change the amount or cancel the purchase later");
                                            sc.nextLine();
                                            continue;
                                        }
                                    } catch (InputMismatchException e) {
                                        System.out.println("Please, write a valid integer number");
                                        sc.nextLine();
                                        continue;
                                    }
                                }
                            }
                        }
                    } else if (replace.equalsIgnoreCase("delete")) {
                        productcart.remove(selection);
                        amountcart.remove(selection);
                        cartprice.remove(selection);
                        loop = false;
                    } else {
                        System.out.println("Please, answer with delete or change");
                        continue;
                    }
                }
                else{
                    System.out.println("Please, write a number between 0 and "+counter);
                }
            } catch (InputMismatchException e) {
                System.out.println("Please, write a valid number between 1 and " + counter);
                sc.nextLine();
                continue;
            }
        }
    }
    public static void famountreview(Scanner sc, ArrayList<Integer> productcart,  ArrayList<String> products, ArrayList<Double> cartprice, ArrayList<Integer> amountcart, ArrayList<Double> prices){ // Similar than the last part of productreview, program asks the index of amount to change, later asks new amount and with .set change the value. Later change the price too using a loop for to get the correct price through the ArrayList prices and amountochange (which is an index too), later a new primitive called newprice is multiply by new amount and changed to the list of user's prices.
        boolean loop = true;
        boolean loop1 = true;
        for(int i = 0; i<productcart.size(); i++) {
            System.out.println((1+i)+"-- PRODUCT-->"+products.get(productcart.get(i))+"-- AMOUNT--"+amountcart.get(i)+" --"+String.format("%.2f", cartprice.get(i))+"$");
        }
        while(loop){
            System.out.println("Which amount do you want to change? Write the number which is before of product name. If you don't want to change something, write -1");
            try {
                int amountochange = sc.nextInt();
                amountochange--;
                sc.nextLine();
                if (amountochange >=0 && amountochange < productcart.size()){
                    while(loop1) {
                        System.out.println("What is the new amount to purchase? Write a valid integer number");
                        try {
                            int newamount = sc.nextInt();
                            double newprice = 0;
                            sc.nextLine();
                            if(newamount >0){
                                amountcart.set(amountochange, newamount);
                                for (int n=0; n<prices.size(); n++ ){
                                    if( productcart.get(amountochange) == n){
                                        newprice = prices.get(n) * newamount;
                                    }
                                }
                                cartprice.set(amountochange, newprice);
                                loop = false;
                                loop1 = false;
                            }
                            else{
                                System.out.println("Please, write an integer number higher than 0");
                                continue;
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Please, write a valid integer number");
                            sc.nextLine();
                            continue;
                        }
                    }
                }
                else if(amountochange == -1){
                    System.out.println("Coming back to the summary...");
                }
                else{
                    System.out.println("Please, write a number in the list");
                    continue;
                }
            }
            catch(InputMismatchException e){
                System.out.println("Please, write a valid integer number");
                sc.nextLine();
                continue;
            }
        }
    }
    public static ArrayList<Double> fpriceperunit(ArrayList<Integer> productcart, ArrayList<Integer> amountcart, ArrayList<Double> cartprice){ //Basic operations to get the price per unit, using a loop for to get all elements inside user's cart, and adding the result of dividing total price between amount,
        ArrayList<Double> priceperunit = new ArrayList<>();
        for(int i =0; i<productcart.size();i++){
            priceperunit.add(cartprice.get(i)/amountcart.get(i));
        }
        return priceperunit;
    }
    public static String fhighest(ArrayList<Integer> productcart, ArrayList<Double> priceperunit, ArrayList<String> products ){ //To get the highest price program use a loop for, which with copy (primitive with first Arrays element) and index to save the position, travels productcart list (with has the same length that cartprice or amountcart) and compare the first price (0) with other prices, and if anyone is higher, copy take that value and index too (correct index). At the end, with the highest value and its index program return name of most expensive product from the list of products, using like index the value of the cart product(my next step is learn objets, with that I could return the price too instead of just the name)
        double copy = priceperunit.get(0);
        int index = 0;
        for(int i=1; i<productcart.size();i++){
            if(priceperunit.get(i)>copy){
                copy = priceperunit.get(i);
                index = i;
            }
        }
        String highestprice =  products.get(productcart.get(index));
        return highestprice;
    }
    public static String flowest(ArrayList<Integer> productcart, ArrayList<Double> priceperunit, ArrayList<String> products ){ // Same than highest price function, but instead of > using <, to get the lowest value.
        double copy = priceperunit.get(0);
        int index = 0;
        for(int i=1; i<productcart.size();i++){
            if(priceperunit.get(i)<copy){
                copy = priceperunit.get(i);
                index = i;
            }
        }
        String lowestprice =  products.get(productcart.get(index));
        return lowestprice;
    }
    public static double faveragecost(ArrayList<Double> cartprice, ArrayList<Integer> amountcart){ // basic average operation, with a loop for price sum all prices and amount all amounts, later they are divide themselves.
        int amount = 0;
        double price =0;
        for(int i=0; i<cartprice.size(); i++){
            price+= cartprice.get(i);
            amount+= amountcart.get(i);
        }
        double average = price/amount;
        return average;
    }
    public static void ffinalsummary(ArrayList<Integer> productcart, ArrayList<String> products, ArrayList<Integer> amountcart, ArrayList<Double> cartprice, ArrayList<Double> priceperunit, String highestprice, String lowestprice, double averagecost, double sum){ //Final summary used like a ticket, sum up all operations and ArrayList used.
        System.out.println("Thanks for your purchase! Here is the ticket of your purchase:");
        for(int i=0; i<productcart.size(); i++){
            System.out.println((i+1)+"-- PRODUCT--> "+products.get(productcart.get(i))+"-- AMOUNT-->"+amountcart.get(i)+"-- PRICE-->"+String.format("%.2f",cartprice.get(i))+"$. (price per unit->"+priceperunit.get(i)+"$)");
        }
        System.out.println("TOTAL PRICE-->"+String.format("%.2f", sum)+"$");
        System.out.println("Average price among all products is -->"+String.format("%.2f", averagecost)+"$");
        System.out.println("The most expensive product is -->"+highestprice);
        System.out.println("The cheapest product is -->"+lowestprice);
        System.out.println("THANKS FOR YOUR PURCHASE!");
    }
    public static boolean fend(Scanner sc){ //Final function which give user option to does another purchase or just finish his travels.
        while(true) {
            System.out.println("Do you want to do another purchase? Answer with yes or no");
            String end = sc.nextLine();
            if (end.equalsIgnoreCase("yes")) {
                System.out.println("Ok, coming back to the beginning...");
                return true;
            } else if (end.equalsIgnoreCase("no")) {
                System.out.println("Perfect, thanks for use our services!");
                return false;
            } else {
                System.out.println("Please, answer with yes or no");
                continue;
            }
        }
    }
    public static void main(String[] args){ //Main function which links all anterior functions, using mainloops to order the program and declaring Scanners and decimals
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        boolean mainloop = true;
        while(mainloop) {
            System.out.println("Welcome to the supermarket web!");
            ArrayList<String> products = new ArrayList<>();
            ArrayList<Double> prices = new ArrayList<>();
            ArrayList<Integer> productcart = new ArrayList<>();
            ArrayList<Integer> amountcart = new ArrayList<>();
            ArrayList<Double> cartprice = new ArrayList<Double>();
            fproducts(products);
            fprices(prices);
            boolean ifadd = true;
            while(ifadd) {
                boolean loop = true;
                while (loop) {
                    flist(products, prices);
                    fproductcart(productcart, sc, products);
                    fproductamount(amountcart, sc);
                    cartprice = fcartprices(productcart, amountcart, prices);
                    loop = fcontinue(sc, products, productcart, amountcart, cartprice);
                    ifadd = false;
                }
                boolean loop1 = true;
                while (loop1) {
                    double sum = fsum(cartprice);
                    String decision = freview(sc, products, productcart, amountcart, cartprice, sum);
                    if (decision.equalsIgnoreCase("no")) {
                        ArrayList<Double> priceperunit = fpriceperunit(productcart, amountcart, cartprice);
                        String highestprice = fhighest(productcart, priceperunit, products);
                        String lowestprice = flowest(productcart, priceperunit, products);
                        double averagecost = faveragecost(cartprice, amountcart);
                        ffinalsummary(productcart, products, amountcart, cartprice, priceperunit, highestprice, lowestprice, averagecost, sum);
                        mainloop = fend(sc);
                        loop1 = false;
                    } else if (decision.equalsIgnoreCase("product")) {
                        fproductreview(sc, productcart, products, prices, amountcart, cartprice);
                    } else if (decision.equalsIgnoreCase("amount")) {
                        famountreview(sc, productcart, products, cartprice, amountcart, prices);
                    } else if (decision.equalsIgnoreCase("add")) {
                        loop1 = false;
                        ifadd = true;
                        continue;
                    } else {
                        System.out.println("Thanks for using our services, if you change your decision, come again, we'll wait for you!");
                        break;
                    }
                }
            }
        }
    }
}
