//Product Inventory Value Calculation with Conditional Discount Using OOP.
import java.util.*;
class Product{
    String productName;
    double price;
    int quantity;

    Product(String productName,double price, int quantity){
        this.productName=productName;
        this.price=price;
        this.quantity=quantity;
    }
    double discPrice(){
        double dPrice;
        if(price>5000){
            dPrice=price-0.1*price;
        }
        else
            dPrice=price;
        return dPrice;
    }
    double totalInventory(){
        double totalInv;
        if(price>5000){
            totalInv=quantity*(price-0.1*price);
        }
        else
            totalInv=quantity*price;
        return totalInv;
    }

    void display(){
        System.out.printf("Product Name: %s\nOriginal Price: %.1f\nDiscounted Price: %.1f\nTotal Inventory Value: %.1f\n",productName,price,this.discPrice(),this.totalInventory());
    }
}
public class Solution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String prodName=sc.nextLine();
        double price=sc.nextDouble();
        int qty=sc.nextInt();

        Product p1=new Product(prodName,price,qty);

        p1.display();
        sc.close();
    }
}
