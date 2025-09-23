package Tisha_Lab24_04_A1;

public class CurrencyRate {

    private String date;
    private double rate;

    public CurrencyRate(String date, double rate) {
        this.date = date;
        this.rate = rate;
    }

    public String getDate() {
        return date;
    }

    public double getRate() {
        return rate;
    }

    @Override
    public String toString() {
        return "CurrencyRate{" +
                "date='" + date + '\'' +
                ", rate=" + rate +
                '}';
    }
}
