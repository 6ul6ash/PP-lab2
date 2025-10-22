package Product;
import java.util.Scanner;
import java.time.LocalDate;

public class Product {
    private int id;
    private String name;
    private String company;
    private int price;
    private LocalDate expirationDate;
    private int amount;

    //constructor
    public Product(int id, String name, String company, int price, LocalDate expirationDate, int amount) {
        this.id = id;
        this.name = name;
        this.company = company;
        this.price = price;
        this.expirationDate = expirationDate;
        this.amount = amount;
    }

    //methods
    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCompany() { return company; }
    public int getPrice() { return price; }
    public LocalDate getExpirationDate() { return expirationDate; }
    public int getAmount() { return amount; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCompany(String company) { this.company = company; }
    public void setPrice(int price) { this.price = price; }
    public void setExpirationDate(LocalDate expirationDate) { this.expirationDate = expirationDate; }
    public void setAmount(int amount) { this.amount = amount; }


    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", company='" + company + '\'' +
                ", price=" + price +
                ", expirationDate=" + expirationDate +
                ", amount=" + amount +
                '}';
    }
}
