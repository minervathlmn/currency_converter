package Tisha_Lab24_04_A1;

import java.util.List;

class PopularCurrencyView {
    private ApplicationCurrency currency1;
    private ApplicationCurrency currency2;
    private ApplicationCurrency currency3;
    private ApplicationCurrency currency4;

    /**
     * Creates a new PopularCurrencyView object, which displays the table of
     *  information regarding the four most popular currencies, as specified upon
     *  initialisation
     * @param currency1, ApplicationCurrency of a most popular currency
     * @param currency2, ApplicationCurrency of a most popular currency
     * @param currency3, ApplicationCurrency of a most popular currency
     * @param currency4, ApplicationCurrency of a most popular currency
     */
    public PopularCurrencyView(ApplicationCurrency currency1, ApplicationCurrency currency2,
                               ApplicationCurrency currency3, ApplicationCurrency currency4) {
        this.currency1 = currency1;
        this.currency2 = currency2;
        this.currency3 = currency3;
        this.currency4 = currency4;
    }


    /**
     * Method to set a popular currency
     * @param c1, the new first currency
     */
    public void setCurrency1(ApplicationCurrency c1) {
        this.currency1 = c1;
    }


    /**
     * Method to get the first popular currency
     * @return, currency1 value
     */
    public ApplicationCurrency getCurrency1() {
        return currency1;
    }


    /**
     * Method to set a popular currency
     * @param c2, the new second currency
     */
    public void setCurrency2(ApplicationCurrency c2) {
        this.currency2 = currency2;
    }


    /**
     * Method to get the second popular currency
     * @return, currency2 value
     */
    public ApplicationCurrency getCurrency2() {
        return currency2;
    }


    /**
     * Method to set a popular currency
     * @param c3, the new third currency
     */
    public void setCurrency3(ApplicationCurrency c3) {
        this.currency3 = currency3;
    }


    /**
     * Method to get the third popular currency
     * @return, currency3 value
     */
    public ApplicationCurrency getCurrency3() {
        return currency3;
    }


    /**
     * Method to set a popular currency
     * @param c4, the new fourth currency
     */
    public void setCurrency4(ApplicationCurrency c4) {
        this.currency4 = currency4;
    }


    /**
     * Method to get the fourth popular currency
     * @return, currency4 value
     */
    public ApplicationCurrency getCurrency4() {
        return currency4;
    }


    /**
     * Method to display the table of the most popular four currencies
     */
    public void printTable() {
        System.out.println("+-------------------------------------------------+");
        System.out.println("| From/To |   " + currency1.getSymbol() + "   |   " +
                currency2.getSymbol() + "   |   " + currency3.getSymbol() + "   |   " +
                currency4.getSymbol() + "   |"
        );

        System.out.println("+-------------------------------------------------+");
        System.out.println("|   " + currency1.getSymbol() + "   |   ---   |  " +
                String.format("%4.2f", currency1.getMostRecentRateToOtherCurrency(currency2.getSymbol())) +
                getFluctuationSymbol(currency1, currency2) + "  |  " +
                String.format("%4.2f", currency1.getMostRecentRateToOtherCurrency(currency3.getSymbol())) + getFluctuationSymbol(currency1, currency3)
                + "  |  " + String.format("%4.2f", currency1.getMostRecentRateToOtherCurrency(currency4.getSymbol())) + getFluctuationSymbol(currency1, currency4) + "  |");

        System.out.println("|   " + currency2.getSymbol() + "   |  " +
                String.format("%4.2f", currency2.getMostRecentRateToOtherCurrency(currency1.getSymbol())) + getFluctuationSymbol(currency2, currency1) + "  |  ---    |  " +
                String.format("%4.2f", currency2.getMostRecentRateToOtherCurrency(currency3.getSymbol())) + getFluctuationSymbol(currency2, currency3) + "  |  " +
                String.format("%4.2f", currency2.getMostRecentRateToOtherCurrency(currency4.getSymbol())) + getFluctuationSymbol(currency2, currency4) + "  |");

        System.out.println("|   " + currency3.getSymbol() + "   |  " +
                String.format("%4.2f", currency3.getMostRecentRateToOtherCurrency(currency1.getSymbol())) + getFluctuationSymbol(currency3, currency1) + "  |  " +
                String.format("%4.2f", currency3.getMostRecentRateToOtherCurrency(currency2.getSymbol())) + getFluctuationSymbol(currency1, currency2) + "  |  ---    |  " +
                String.format("%4.2f", currency3.getMostRecentRateToOtherCurrency(currency4.getSymbol())) + getFluctuationSymbol(currency3, currency4) + "  |");

        System.out.println("|   " + currency4.getSymbol() + "   |  " +
                String.format("%4.2f", currency4.getMostRecentRateToOtherCurrency(currency1.getSymbol())) + getFluctuationSymbol(currency4, currency1) + "  |  " +
                String.format("%4.2f", currency4.getMostRecentRateToOtherCurrency(currency2.getSymbol())) + getFluctuationSymbol(currency4, currency2) + "  |  " +
                String.format("%4.2f", currency4.getMostRecentRateToOtherCurrency(currency3.getSymbol())) + getFluctuationSymbol(currency4, currency3) + "  |  ---    |");
        System.out.println("+-------------------------------------------------+");

    }


    /**
     * Method to get the fluctuation symbol between two currencies
     * @param c1, first currency to be compared
     * @param c2, second currency to be compared
     * @return, the String value for arrows to show the difference between two currencies
     */
    public String getFluctuationSymbol(ApplicationCurrency c1, ApplicationCurrency c2) {
        Fluctuation fluct = getFluctuation(c1, c2);
        if (fluct == Fluctuation.DECREASE) {
            return "↓";
        } else if (fluct == Fluctuation.INCREASE) {
            return "↑";
        } else {
            return " ";
        }
    }


    /**
     * Methood to get the fluctuation between two currencies
     * @param c1, the first currency to be compared
     * @param c2, the second currency to be compared
     * @return, the Fluctutation value between the two currencies
     */
    public Fluctuation getFluctuation(ApplicationCurrency c1, ApplicationCurrency c2) {
        // need to compare current rate of c1 to c2 to previous rate of c1 to c2
        // step 1 = get most recent rate of c1 -> c2
        double mostRecentRate = c1.getMostRecentRateToOtherCurrency(c2.getSymbol());
        // step 2 = get rate that comes before most recent rate of c1 -> 2
        //String previousDate = "27/08/24"; // need to figure out how to keep track of dates
        List<List<Object>> rateList = c1.getRateList(c2.getSymbol());
        if (rateList == null || rateList.size() < 2){
            return null;
        }
        String previousDate = rateList.get(rateList.size() - 2).get(0).toString();
        double previousRate = c1.getRateToOtherCurrencyByDate(c2.getSymbol(), previousDate);
        // step 3 = compare if most recent rate is higher or less than prev rate
        if (mostRecentRate < previousRate) {
            return Fluctuation.DECREASE;
        } else if (mostRecentRate > previousRate) {
            return Fluctuation.INCREASE;
        } else if (mostRecentRate == previousRate) {
            return Fluctuation.NEUTRAL;
        } else {
            // in the case that unable to compare / comparison is invalid - should maybe do some checks above
            return Fluctuation.NEUTRAL;
        }
    }
}