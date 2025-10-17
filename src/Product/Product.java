package Product;
import java.util.Scanner;
import java.time.LocalDate;

public class Product {
    int Id;
    String Name;
    String Company;
    int Price;
    LocalDate ExperationDate;
    int Amount;

    //constructor
    public Product(int Id, String Name, String Company, int Price, LocalDate ExperationDate, int Amount){
        this.Id = Id;
        this.Name = Name;
        this.Company = Company;
        this.Price = Price;
        this.ExperationDate = ExperationDate;
        this.Amount = Amount;
    }

    //methods
    public void setValue(){
        System.out.println("Enter price:");
        Scanner input = new Scanner(System.in);
        this.Price = input.nextInt();
    }

    public int getValue(){
        return this.Price;
    }

    public String toString() {
        return "Product{Id=" + Id +
                ", Name='" + Name + '\'' +
                ", Company='" + Company + '\'' +
                ", Price=" + Price +
                ", ExperationDate='" + ExperationDate + '\'' +
                ", Amount=" + Amount +
                '}';
    }
}
