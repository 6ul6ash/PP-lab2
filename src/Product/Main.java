package Product;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main{
    public static void main (String[] args){
        Product[] products = new Product [4];

        products[0] = new Product(1, "Milk", "DairyCo", 25, LocalDate.of(2025, 2, 15), 10);
        products[1] = new Product(2, "Milk", "FarmFresh", 27, LocalDate.of(2025, 3, 1), 12);
        products[2] = new Product(3, "Bread", "BakerHouse", 18, LocalDate.of(2025, 1, 5), 20);
        products[3] = new Product(4, "Cheese", "DairyLand", 45, LocalDate.of(2025, 6, 10), 8);

        System.out.println("\nEnter name:");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println("\nProducts with name " + name + ":");
        printByName(products, name);

        System.out.println("\nEnter price:");
        int price = sc.nextInt();
        System.out.println("\nProducts with price " + price + ":");
        printByPrice(products, price, name);

        System.out.println("\nEnter date like YYYY-MM-DD:");
        Scanner dt = new Scanner(System.in);
        String input = dt.nextLine();
        LocalDate date = LocalDate.parse(input);
        printByDate(products, date);
    }

    public static void printByName(Product[] products, String name){
        for(Product p: products){
            if(p.getName().equals(name)){
                System.out.println(p.toString());
            }
        }
    }

    public static void printByPrice(Product[] products, int price, String name){
        for(Product p: products){
            if(p.getPrice() < price && p.getName().equals(name)){
                System.out.println(p.toString());
            }
        }
    }

    public static void printByDate(Product[] products, LocalDate date){
        for(Product p: products){
            if(p.getExpirationDate().isAfter(date)){
                System.out.println(p.toString());
            }
        }
    }
}