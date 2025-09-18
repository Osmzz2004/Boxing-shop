import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
public class Driver
{
    ArrayList<BoxingEquipment> equipmentList;

    public Driver()
    {
        Scanner scan = new Scanner(System.in);
        equipmentList = new ArrayList<BoxingEquipment>();
        System.out.println("\f");
        int menuOption;

        String inputPassword;
        String password = "123";
        int maxAttempts = 3;
        int attempts = 0;
        do{
            menuOption = TopLevelMenu();
            if (menuOption == 1)
            {
                customerMenu();
            }
            else if (menuOption == 2)
            {
                
                        staffMenu();
                    
            }
        }while(menuOption != 3);

    }

    public int TopLevelMenu()
    {
        Scanner scan = new Scanner(System.in);
        int option;
        System.out.println("\f");

        System.out.println("\nOSM Boxing shop - Stock Control System");
        System.out.println("\n========================================");
        System.out.println("1. Customer Menu");
        System.out.println("2. Staff Menu");
        System.out.println("3. Exit System");
        System.out.println("\n\n\n\nEnter a menu option:");
        option = scan.nextInt();
        scan.nextLine();
        return option;
    }

    public void customerMenu()
    {
        Scanner scan = new Scanner(System.in);

        int option;
        do{
            System.out.println("\f");
            System.out.println("Customer Menu");
            System.out.println("\n=============");
            System.out.println("\n1. Display all boxing clothing for sale");
            System.out.println("2. Display all punching bags for sale");
            System.out.println("3. Buy one or more boxing gears");
            System.out.println("4. Buy one or more punching bags");
            System.out.println("5. Exit Customer menu");
            System.out.println("\n\n\nEnter a menu option");
            option = scan.nextInt();
            scan.nextLine();

            if (option ==1)
            {
                displayClothing();
                delayClear();
            }
            else if (option == 2)
            {
                displayBags();
                delayClear();
            }
            else if (option == 3)
            {
                purchaseBoxingGear();
                delayClear();
            }
            else if (option == 4)
            {
                purchasePunchingBags();
            }
            else if (option == 5)
            {
                System.out.println("\f");
            }
        } while (option != 5);
    }

    public void displayClothing()
    {
        System.out.println("\f");
        System.out.println("<<<<< Boxing clothes for sale >>>>>");
        System.out.println("------------------------------------");
        BoxingGear g;
        for (BoxingEquipment b : equipmentList)
        {
            if (b instanceof  BoxingGear)
            {
                g = ( BoxingGear) b;
                System.out.println(g.toString());
            }
        }
    }

    public void displayBags()
    {
        System.out.println("\f");
        System.out.println("<<<<< Punching bags for sale >>>>>");
        System.out.println("-----------------------------------");
        PunchingBags p;
        for (BoxingEquipment b : equipmentList)
        {         
            if (b instanceof PunchingBags)
            {
                p = (PunchingBags) b;
                System.out.println(p.toString());              
            }
        }
    }

    public void purchaseBoxingGear()
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("\f");
        int quantity,price,stock;
        String productName,colour,size,material;
        BoxingGear b;
        System.out.println("<<<<< Purchase Boxing Gear >>>>>");
        System.out.println("---------------------------------");
        System.out.println("\nEnter name of the product you wish to buy:");
        productName = scan.nextLine();
        System.out.println("\nEnter the colour of your chosen product:");
        colour = scan.nextLine();
        System.out.println("\nEnter the material of your chosen product:");
        material = scan.nextLine();
        System.out.println("\nEnter the size of your chosen product:");
        size = scan.nextLine();
        System.out.println("\nEnter the quantity you wish to purchase");
        quantity = scan.nextInt();
        scan.nextLine();
        b = findGear(productName,colour,material,size,quantity);

        if (b == null)
        {
            System.out.println("This product does not exist in the shop!");
        }
    }

    public BoxingGear findGear(String name,String colour,String material,String size,int quantity)
    {
        BoxingGear b = null;

        for (BoxingEquipment e : equipmentList)
        {
            if (e instanceof BoxingGear)
            {
                b = (BoxingGear) e; 
                if (quantity > b.getStock())
                {
                    System.out.println("Not enough in stock");
                }

                else if (name.equalsIgnoreCase(b.getProduct()) && colour.equalsIgnoreCase(b.getColour()) && material.equalsIgnoreCase(b.getMaterial()) && size.equalsIgnoreCase(b.getSize()))
                {
                    System.out.println("Purchase successful!");
                    b.minusStock(quantity);
                }
            }
        }
        return b;
    } 

    public void purchasePunchingBags()
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("\f");
        int quantity,bagHeight,bagWeight;
        String productName,colour;
        PunchingBags p;
        System.out.println("<<<<< Purchase Punching Bags >>>>>");
        System.out.println("-----------------------------------");
        System.out.println("\nEnter name of the product you wish to buy:");
        productName = scan.nextLine();
        System.out.println("\nEnter the colour of your chosen product:");
        colour = scan.nextLine();
        System.out.println("\nEnter the height of your chosen bag:");
        bagHeight = scan.nextInt();
        scan.nextLine();
        System.out.println("\nEnter the weight of your chosen bag:");
        bagWeight = scan.nextInt();
        scan.nextLine();
        System.out.println("\nEnter the quantity you wish to purchase");
        quantity = scan.nextInt();
        scan.nextLine();
        p = findBags(productName,colour,bagHeight,bagWeight,quantity);

    }

    public PunchingBags findBags(String name,String colour,int bagHeight,int bagWeight,int quantity)
    {
        PunchingBags p = null;

        for (BoxingEquipment b : equipmentList)
        {
            p = (PunchingBags) b; 
            if (p instanceof PunchingBags)
            {
                if (p == null)
                {
                    System.out.println("This product does not exist in the shop!");
                }
                else if (quantity > p.getStock())
                {
                    System.out.println("Not enough in stock");
                }

                else if (name.equalsIgnoreCase(p.getProduct()) && colour.equalsIgnoreCase(p.getColour()) && bagHeight == p.getBagHeight() && bagWeight == p.getBagWeight())
                {
                    System.out.println("Purchase successful!");
                    p.minusStock(quantity);
                }
            }
        }
        return p;
    } 

    public void staffMenu()
    {
        Scanner scan = new Scanner(System.in);
        int option;
        do{
            System.out.println("\f");
            System.out.println("Staff Menu");
            System.out.println("\n==========");
            System.out.println("\n1. Add new type of boxing gear to the stock list");
            System.out.println("2. Add new type of punching bags to the stock list");
            System.out.println("3. Update the stock level for an existing table or chair with a new delivery");
            System.out.println("4. Exit saff menu");
            System.out.println("\n\n\nEnter a menu option:");
            option = scan.nextInt();
            scan.nextLine();
            if (option == 1)
            {
                addBoxingGear();
                delayClear();
            }
            else if (option == 2)
            {
                addPunchingBags();
                delayClear();
            }
            else if (option == 4)
            {
                System.out.println("\f");
            }
        } while(option != 4);
    }

    public void addBoxingGear()
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("\f");
        String product,material,colour,size;
        int price,stock;
        BoxingGear b1 = new  BoxingGear();

        System.out.println("<<<<< Add boxing gear to stock list >>>>>");
        System.out.println("------------------------------------------");
        System.out.println("\nEnter the name of the product:");
        product = scan.nextLine();
        System.out.println("\nEnter the colour of the product:");
        colour = scan.nextLine();
        System.out.println("\nEnter the size of the product:");
        size = scan.nextLine();
        System.out.println("\nEnter material of the product:");
        material = scan.nextLine();
        System.out.println("\nEnter the price of the product:");
        price = scan.nextInt();
        scan.nextLine();
        System.out.println("\nEnter the stock level of the product:");
        stock = scan.nextInt();
        scan.nextLine();
        System.out.println("\n\nSuccessfully added product to the stock list!");

        BoxingGear b = new  BoxingGear(price,colour,product,stock,size,material);
        equipmentList.add(b);
    }

    public void addPunchingBags()
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("\f");
        String product,colour;
        int price,stock,bagHeight,bagWeight;
        PunchingBags p1 = new  PunchingBags();

        System.out.println("<<<<< Add a punching bag to the stock list >>>>>");
        System.out.println("-------------------------------------------------");
        System.out.println("\nEnter the name of the product:");
        product = scan.nextLine();
        System.out.println("\nEnter the colour of the punching bag:");
        colour = scan.nextLine();
        System.out.println("\nEnter the height of the punching bag:");
        bagHeight = scan.nextInt();
        scan.nextLine();
        System.out.println("\nEnter the weight of the punching bag:");
        bagWeight = scan.nextInt();
        scan.nextLine();
        System.out.println("\nEnter the price of the punching bag:");
        price = scan.nextInt();
        scan.nextLine();
        System.out.println("\nEnter the stock level of the product:");
        stock = scan.nextInt();
        scan.nextLine();
        System.out.println("\n\nSuccessfully added product to the stock list!");

        PunchingBags p = new  PunchingBags(price,colour,product,stock,bagHeight,bagWeight);
        equipmentList.add(p);
    }

   
    
    

    public void delayClear()
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("\n\n\nPress enter to continue...");
        scan.nextLine();
    }

    public static void main(String[] args)
    {
        new Driver();
    }
}
