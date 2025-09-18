import java.io.*;
public class BoxingEquipment
{
    private double price;
    private String colour;
    private String product;
    private int stock;

    public BoxingEquipment()
    {
       this.price = 0;
       this.colour = "";
       this.product = "";
       this.stock = 0;
    }

    public BoxingEquipment(double price,String colour,String product,int stock)
    {
       this.price = price;
       this.colour = colour;
       this.product = product;
       this.stock = stock;
    }
    
    public double getPrice()
    {
        return this.price;
    }
    
    public String getColour()
    {
        return this.colour;
    }
    
    public String getProduct()
    {
        return this.product;
    }
    
    public int getStock()
    {
        return this.stock;
    }
    
    public void setPrice(double Price)
    {
        this.price = price;
    }
    
    public void setColour(String colour)
    {
        this.colour = colour;
    }
    
    public void setProduct(String product)
    {
        this.product = product;
    }
    
    public void setStock(int stock)
    {
        this.stock = stock;
    }
    
    public void minusStock(int quantity)
    {
        this.stock = this.stock - quantity;
    }
    
    public String toString()
    {
        return "\nProduct name : " + this.product + "\n" +
        "Colour : " + this.colour + "\n" +
        "Price : " + "$" + this.price + "\n" +
        "Stock level : " + this.stock;
    }
}
