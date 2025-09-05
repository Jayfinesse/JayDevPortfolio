package P1;

import java.util.ArrayList;

public class Wallet {
    private ArrayList<Bill> billsList;

    
    public Wallet() {
        billsList = new ArrayList<>();
    }

    
    public void addBill(int value, String series) {
        billsList.add(new Bill(value, series));
    }

   
    public int totValue() {
        int total = 0;
        for (Bill b : billsList) {
            total += b.getValue();
        }
        return total;
    }

    
    public void displayAll() {
        for (Bill b : billsList) {
            System.out.println(b);
        }
    }

   
    public int countBySeries(String sn) {
        int count = 0;
        for (Bill b : billsList) {
            if (b.getSeries().contains(sn)) {
                count++;
            }
        }
        return count;
    }
}
