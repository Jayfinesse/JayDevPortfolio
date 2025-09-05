package P1;

public class Bill {
    private int value;       
    private String series;   

    
    public Bill(int value, String series) {
        this.value = value;
        this.series = series;
    }

    
    public int getValue() {
        return value;
    }

    public String getSeries() {
        return series;
    }

    
    @Override
    public String toString() {
        return "Bill{ $" + value + ", series='" + series + "' }";
    }
}
