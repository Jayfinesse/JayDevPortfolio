package P1;

/**
 * OOPDA Lab 2-1   Wallet
 * 
 * Student: TahJay Phillips
 *
 * Attribution: Online resources were used to explain the requirements due to me missing class the document was hard to read.
 * 
 *//***Java Tutorial - 23 - ArrayList @author Absolute Zero.
 *//***Collection review slides on canvas made by Professor JackMeyers.
 *
 * Purpose: this project demonstrates the functionality of the wallet.
 * 
 * @author TahJay Phillips
 * @version (09/05/2025)
 * 
 * 
 */
public class Tester {
    public static void main(String[] args) {
        Wallet myMoney = new Wallet();
        
        myMoney.addBill(50, "2004A");
        myMoney.addBill(100, "2013B");
        myMoney.addBill(5, "2004A");
        myMoney.addBill(20, "2009C");
        myMoney.addBill(1, "2015D");
        myMoney.addBill(50, "2000F");
        myMoney.addBill(1, "2011C");
        myMoney.addBill(20, "2004A");
        
        System.out.println("All bills:");
        myMoney.displayAll();
        
        System.out.println("\nTotal value of bills: $" + myMoney.totValue());
        
        String searchSeries = "2004A";
        
        int count = myMoney.countBySeries(searchSeries);
        
        System.out.println("\nNumber of bills in series " + searchSeries + ": " + count);
    }
}
