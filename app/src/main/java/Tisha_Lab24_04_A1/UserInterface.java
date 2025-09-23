package Tisha_Lab24_04_A1;

import java.time.LocalDate;
import java.util.*;
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import java.io.File;
//import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Map;

public class UserInterface {
//    String startDate;
//    String endDate;
//    String currency;
    private String user_type = "Admin";
    private ArrayList<String> popularCurrencies; // for the admin to update the popular currencies

    private boolean isTestMode = false;

    // Functions for normal users
    private static final ArrayList<String> normal_functions = new ArrayList<>(Arrays.asList(
            "Convert money",
            "Display most popular currencies",
            "Summary of the conversion rates"
    ));

    // Functions only for admin
    private static final ArrayList<String> extended_functions = new ArrayList<>(Arrays.asList(
            "Add new currency types",
            "Add new exchange rates",
            "Update popular currencies"
    ));

    private Scanner scanner;
    private ArrayList<String> currencies;
    private currencyAdd_and_save matrix;  // Assuming this is defined elsewhere


    /**
     * Default constructor
     */
    public UserInterface() {
        scanner = new Scanner(System.in);
        matrix = new currencyAdd_and_save();  // Assuming this exists
        currencyDataLoad load = new currencyDataLoad();
        currencies = new ArrayList<>(load.getCurrency("currencyData.json"));
        this.popularCurrencies = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            popularCurrencies.add(currencies.get(i));
        }

    }

    /**
     * Sets the UserInterface to run in testMode (for testing purposes).
     * Bypassing some methods such as infinite loops and
     *   simulating exits instead of terminating the program.
     */
    public void setTestMode(boolean testMode) {
        this.isTestMode = testMode;
    }

    /**
     * Sets or update the Scanner that accepts user input (for testing purposes).
     * @param scanner, the Scanner object to pass input.
     */
    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Method to display welcome message and handle the main loop.
     * Normal mode: repeatedly prompts the user to set their type and select a function.
     *   Runs an infinite loop until the user opt to exit the application or return to the main menu.
     * Test mode: skips the interactive loop and only display the welcome message without taking any input.
     */
    public void welcome() {
        System.out.println("Hi! Welcome to our currency converter.");

        if (!isTestMode) {
            boolean loopFlag = true;
            while (loopFlag) {
                loopFlag = set_userType();

                if (!loopFlag) {
                    return;
                } else {
                    boolean looping = true;
                    while (looping) {
                        looping = executeFunction();
                        if (looping) System.out.println("\nReturning to the main menu...\n");
                    }
                }
            }
        }
    }


    /**
     * Method to set the user type to either "Admin" or "User" based on input.
     * Repeatedly prompts the user to give a valid input before continuing to the next operation.
     * User can type "BACK" to go back to previous menu.
     * User can type "EXIT" or "QUIT" to exit the application.
     *
     * @return true if the user provides a valid input, false otherwise
     */
    public boolean set_userType() {
        while (true) {
            System.out.print("\nAre you an admin? (Y/N): ");
            String answer = scanner.nextLine().trim();

            if ("EXIT".equalsIgnoreCase(answer) || "QUIT".equalsIgnoreCase(answer)) {
                System.out.println("Exiting...");
                exitApplication();
                return false;
            } else if ("Y".equalsIgnoreCase(answer) || "YES".equalsIgnoreCase(answer)) {
                user_type = "Admin";
                break;
            } else if ("N".equalsIgnoreCase(answer) || "NO".equalsIgnoreCase(answer)) {
                user_type = "User";
                break;
            } else {
                System.out.println("Sorry, that is not a valid type of user.\n");
            }
        }
        System.out.println("User type set to: " + user_type);
        System.out.println("Type 'back' at any time to return to the previous menu.");
        return true;
    }

    /**
     * Gets the current user type.
     *
     * @return the user type (i.e. "Admin" or "User").
     */
    public String get_userType() {
        return user_type;
    }


    /**
     * Method to display the available functions to the user (based on their type).
     * Additional option "EXIT" available to both user types to exit the application.
     *
     * @param total_options, the total number of functions available.
     */
    public void displayFunctions(int total_options) {
        System.out.println("\nSelect a function by entering its corresponding number:");

        // display normal functions
        for (int i = 0; i < normal_functions.size(); i++) {
            System.out.println("    " + (i + 1) + ". " + normal_functions.get(i));
        }

        // display extended functions
        if (total_options > normal_functions.size() + 1) {
            for (int i = 0; i < extended_functions.size(); i++) {
                System.out.println("    " + (i + 1 + normal_functions.size()) + ". " + extended_functions.get(i));
            }
        }
        System.out.println("    " + total_options + ". Exit");
    }

    /**
     * Method for function execution.
     * Repeatedly prompts the user to select a valid function before executing it.
     * User can type "BACK" to go back to previous menu.
     * User can type "EXIT" or "QUIT" to exit the application.
     *
     * @return true if the user chooses a valid option, false otherwise.
     */
    public boolean executeFunction() {
        int total_options = normal_functions.size() + 1 + ("Admin".equals(user_type) ? extended_functions.size() : 0);

        displayFunctions(total_options);

        while (true) {
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine().trim();

            if ("BACK".equalsIgnoreCase(input)) {
                return false;
            } else if ("EXIT".equalsIgnoreCase(input) || "QUIT".equalsIgnoreCase(input)) {
                System.out.println("Exiting...");
                exitApplication();
                return false;
            }

            int func;
            try {
                func = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.\n");
                continue;
            }

            if (func == total_options) {  // Exit
                System.out.println("Exiting...");
                exitApplication();
                return false;
            } else {
                System.out.print("\n");
                switch (func) {
                    case 1:
                        convertMoney();
                        break;
                    case 2:
                        displayPopular();
                        break;
                    case 3:
                        summary();
                        break;
                    case 4:
                        add_currency();
                        break;
                    case 5:
                        if ("Admin".equals(user_type)) {
                            add_exchangeRate();
                        } else {
                            System.out.println("Invalid option. You do not have the access to this function.\n");
                        }
                        break;
                    case 6:
                        if ("Admin".equals(user_type)) {
                            updatePopularCurrencies();
                        } else {
                            System.out.println("Invalid option. You do not have the access to this function.\n");
                        }
                        break;
                    default:
                        System.out.println("Invalid option.\n");
                }
                return true;
            }
        }
    }


    /**
     * Method to convert between two currencies.
     * Available to both Admin and Normal users.
     * Prompts the user for the amount, a source currency, and a target currency.
     * User can type "BACK" to go back to previous menu.
     * User can type "EXIT" or "QUIT" to exit the application.
     */
    public void convertMoney() {
        double amount;

        while (true) {
            // Enter the amount of money
            System.out.print("Enter the amount of money: ");

            String input = scanner.nextLine().trim();

            if ("BACK".equalsIgnoreCase(input)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(input) || "QUIT".equalsIgnoreCase(input)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else {
                try {
                    amount = Double.parseDouble(input);

                    if (amount <= 0) {
                        System.out.println("Invalid input. Please enter a positive number.\n");
                    } else break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.\n");
                }
            }
        }

        // Display currency choices
        System.out.println("\nAvailable currencies: " + String.join(", ", currencies));

        // Enter current currency code
        String fromCurrency;
        while (true) {
            System.out.print("Enter the current currency code: ");

            fromCurrency = scanner.nextLine().trim().toUpperCase();

            if ("BACK".equalsIgnoreCase(fromCurrency)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(fromCurrency) || "QUIT".equalsIgnoreCase(fromCurrency)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else if (!currencies.contains(fromCurrency)) {
                System.out.println("Invalid currency code. Please try again.\n");
            } else break;
        }

        // Enter target currency code
        String toCurrency;
        while (true) {
            System.out.print("Enter the desired currency code: ");

            toCurrency = scanner.nextLine().trim().toUpperCase();

            if ("BACK".equalsIgnoreCase(toCurrency)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(toCurrency) || "QUIT".equalsIgnoreCase(toCurrency)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else if (fromCurrency.equalsIgnoreCase(toCurrency)) {
                System.out.println("Target currency and current currency must be different. Please try again.\n");
            } else if (!currencies.contains(toCurrency)) {
                System.out.println("Invalid currency code. Please try again.\n");
                break;
            } else break;
        }

        // conversion
        System.out.println("Converting " + amount + " from " + fromCurrency + " to " + toCurrency + "...");

        currencyDataLoad load = new currencyDataLoad();
        Map<String, Map<String, List<List<Object>>>> matrix = load.loadFile("currencyData.json");

        ApplicationCurrency newFromCurrency = new ApplicationCurrency(fromCurrency, matrix);
        ApplicationCurrency newToCurrency = new ApplicationCurrency(toCurrency, matrix);

        double convertedAmount = CurrencyConverter.convertCurrency(newFromCurrency, newToCurrency, amount);

        System.out.println("Converted amount: " + convertedAmount);
    }

    /**
     * Method to display the most popular currencies and their exchange rates.
     * Available to both Admin and Normal users.
     */
    public void displayPopular() {
        System.out.println("Displaying most popular currencies...");

        currencyDataLoad loader = new currencyDataLoad();
        Map<String, Map<String, List<List<Object>>>> matrix = loader.loadFile("currencyData.json");

        ApplicationCurrency c1 = null;
        ApplicationCurrency c2 = null;
        ApplicationCurrency c3 = null;
        ApplicationCurrency c4 = null;

        for (String str : popularCurrencies) {
            if (c1 == null) {
                c1 = new ApplicationCurrency(str, matrix);
            } else if (c2 == null) {
                c2 = new ApplicationCurrency(str, matrix);
            } else if (c3 == null) {
                c3 = new ApplicationCurrency(str, matrix);
            } else if (c4 == null) {
                c4 = new ApplicationCurrency(str, matrix);
            }
        }

        PopularCurrencyView view = new PopularCurrencyView(c1, c2, c3, c4);
        view.printTable();
    }


    /**
     * Method to display a summary of the exchange rates.
     * Accessible to both Admin and Normal users.
     * Prompts the user for two currencies, a start date, and an end date.
     *
     * User can type "BACK" to go back to previous menu.
     * User can type "EXIT" or "QUIT" to exit the application.
     */
    public void summary() {
        System.out.println("Displaying summary of conversion rates...");

        // from currency
        String fromCurrency;
        while (true) {
            System.out.print("Enter the currency code: ");

            fromCurrency = scanner.nextLine().trim().toUpperCase();

            if ("BACK".equalsIgnoreCase(fromCurrency)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(fromCurrency) || "QUIT".equalsIgnoreCase(fromCurrency)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else if (!currencies.contains(fromCurrency)) {
                System.out.println("Invalid currency code. Please try again.\n");
            } else break;
        }

        // to currency
        String toCurrency;
        while (true) {
            System.out.print("Enter the currency code: ");

            toCurrency = scanner.nextLine().trim().toUpperCase();

            if ("BACK".equalsIgnoreCase(toCurrency)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(toCurrency) || "QUIT".equalsIgnoreCase(toCurrency)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else if (fromCurrency.equalsIgnoreCase(toCurrency)) {
                System.out.println("Target currency and current currency must be different. Please try again.\n");
            } else if (!currencies.contains(toCurrency)) {
                System.out.println("Invalid currency code. Please try again.\n");
            } else break;
        }

        // start date
        String startDate;
        while (true) {
            System.out.print("Enter the start date (YYYY-MM-DD): ");

            startDate = scanner.nextLine().trim();

            if ("BACK".equalsIgnoreCase(startDate)) {
                return; // Return to previous menu
            } else if ("EXIT".equalsIgnoreCase(startDate) || "QUIT".equalsIgnoreCase(startDate)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else {
                try {
                    LocalDate.parse(startDate);
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid date format. Please enter the date in YYYY-MM-DD format.\n");
                }
            }
        }

        // end date
        String endDate;
        while (true) {
            System.out.print("Enter the end date (YYYY-MM-DD): ");

            endDate = scanner.nextLine().trim();

            if ("BACK".equalsIgnoreCase(endDate)) {
                return; // Return to previous menu
            } else if ("EXIT".equalsIgnoreCase(endDate) || "QUIT".equalsIgnoreCase(endDate)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else {
                try {
                    LocalDate.parse(endDate);
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid date format. Please enter the date in YYYY-MM-DD format.\n");
                }
            }
        }

        System.out.println("Displaying summary of conversion rates...");

        // Load the matrix using currencyDataLoad
        currencyDataLoad loader = new currencyDataLoad();
        Map<String, Map<String, List<List<Object>>>> matrix = loader.loadFile("currencyData.json");

        if (matrix != null) {
            // Cast matrix to a more general Map<String, Object> type if needed
            Map<String, Object> currencyMap = (Map<String, Object>) (Map) matrix;

            // Create CurrencySummary object
            CurrencySummary currencySummary = new CurrencySummary(startDate, endDate, fromCurrency, toCurrency, currencyMap);

            // Calculate the required metrics
            double averageRate = currencySummary.calculateAverage();
            double medianRate = currencySummary.calculateMedian();
            double stdRate = currencySummary.calculateStandardDeviation();
            double minRate = currencySummary.getMinRate();
            double maxRate = currencySummary.getMaxRate();
            DecimalFormat df = new DecimalFormat("#.###");

            // Display the results
            System.out.println("Average Exchange Rate: " + df.format(averageRate));
            System.out.println("Median Exchange Rate: " + df.format(medianRate));
            System.out.println("Standard Deviation: " + df.format(stdRate));
            System.out.println("Min Exchange Rate: " + df.format(minRate));
            System.out.println("Max Exchange Rate: " + df.format(maxRate));
        } else {
            System.out.println("Error: Could not load currency data.");
        }
    }


    /**
     * Method for an Admin user to add a new currency.
     * Prompts the user for a new currency and initial exchange rates between the new currency and existing currencies.
     * User can type "BACK" to go back to previous menu.
     * User can type "EXIT" or "QUIT" to exit the application.
     */
    public void add_currency() {
        while (true) {

            System.out.print("Enter new currency code: ");

            String newCurrency = scanner.nextLine().toUpperCase();

            if ("BACK".equalsIgnoreCase(newCurrency)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(newCurrency) || "QUIT".equalsIgnoreCase(newCurrency)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else if (currencies.contains(newCurrency)) {
                System.out.println("Currency already exists.");
            } else {
                currencies.add(newCurrency);

                System.out.println("Currency " + newCurrency + " added.");

                // set initial rates
                System.out.print("Enter initial exchange rates...");

                //handle the new currency
                for (String currency : currencies) {
                    if (!currency.equals(newCurrency)) {

                        double toRate;
                        while (true) {
                            System.out.print(newCurrency + " to " + currency + ": ");

                            String input = scanner.nextLine().trim();

                            if ("BACK".equalsIgnoreCase(input)) {
                                return;
                            } else if ("EXIT".equalsIgnoreCase(input) || "QUIT".equalsIgnoreCase(input)) {
                                System.out.println("Exiting...");
                                exitApplication();
                                return;
                            } else {
                                try {
                                    toRate = Double.parseDouble(input);

                                    if (toRate <= 0) {
                                        System.out.println("Invalid input. Please enter a positive number.\n");
                                    } else break;
                                } catch (Exception e) {
                                    System.out.println("Invalid input. Please enter a valid number.\n");
                                }
                            }
                        }
                        matrix.addExchangeRate(newCurrency, currency, LocalDate.now(), toRate);

                        double fromRate;
                        while (true) {
                            System.out.print(currency + " to " + newCurrency + ": ");

                            String input = scanner.nextLine().trim();

                            if ("BACK".equalsIgnoreCase(input)) {
                                return;
                            } else if ("EXIT".equalsIgnoreCase(input) || "QUIT".equalsIgnoreCase(input)) {
                                System.out.println("Exiting...");
                                exitApplication();
                                return;
                            } else {
                                try {
                                    fromRate = Double.parseDouble(input);

                                    if (fromRate <= 0) {
                                        System.out.println("Invalid input. Please enter a positive number.\n");
                                    } else break;
                                } catch (Exception e) {
                                    System.out.println("Invalid input. Please enter a valid number.\n");
                                }
                            }
                        }
                        matrix.addExchangeRate(currency, newCurrency, LocalDate.now(), fromRate);

                        if (isTestMode) break;
                    }
                }

                System.out.println(newCurrency + " has been added successfully.");
                break;
            }
        }
    }


    /**
     * Method for Admin user to add a new exchange rate.
     * Prompts the user for two currencies and their new exchange rate.
     * User can type "BACK" to go back to previous menu.
     * User can type "EXIT" or "QUIT" to exit the application.
     */
    public void add_exchangeRate() {
        String from;
        String to;
        double rate;

        while (true) {
            System.out.print("Enter currency code (FROM): ");
            from = scanner.nextLine().toUpperCase();

            if ("BACK".equalsIgnoreCase(from)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(from) || "QUIT".equalsIgnoreCase(from)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else if (!currencies.contains(from)) {
                System.out.println("Invalid currency code. Please try again.\n");
            } else break;
        }

        while (true) {
            System.out.print("Enter currency code (TO): ");
            to = scanner.nextLine().toUpperCase();

            if ("BACK".equalsIgnoreCase(to)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(to) || "QUIT".equalsIgnoreCase(to)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else if (from.equalsIgnoreCase(to)) {
                System.out.println("Target currency and current currency must be different. Please try again.\n");
            } else if (!currencies.contains(to)) {
                System.out.println("Invalid currency code. Please try again.\n");
            } else break;
        }

        while (true) {
            System.out.print("Enter exchange rate from " + from + " to " + to + ": ");

            String input = scanner.nextLine().trim();

            if ("BACK".equalsIgnoreCase(input)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(input) || "QUIT".equalsIgnoreCase(input)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else {
                try {
                    rate = Double.parseDouble(input);

                    if (rate <= 0) {
                        System.out.println("Invalid input. Please enter a positive number.\n");
                    } else break;
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a valid number.\n");
                }
            }
        }

        // Example implementation to store the exchange rate (assuming CurrencyMatrix exists)
        LocalDate date = LocalDate.now();
        matrix.addExchangeRate(from, to, date, rate);
        System.out.println("Exchange rate added: " + from + " to " + to + " at rate " + rate);
    }

    /**
     * Method for Admin user to update the popular currencies.
     * Prompts the user for four currencies.
     * Every currency must be a valid currency that exists in the JSON file.
     * User can type "BACK" to go back to previous menu.
     * User can type "EXIT" or "QUIT" to exit the application.
     */
    public void updatePopularCurrencies() {
        String newPopularCurrency1;
        String newPopularCurrency2;
        String newPopularCurrency3;
        String newPopularCurrency4;

        System.out.println("\nAvailable currencies: " + String.join(", ", currencies));
        while (true) {
            System.out.print("Please specify the first popular currency: ");
            newPopularCurrency1 = scanner.nextLine().toUpperCase();
            // check that newPopularCurrency1 is valid
            if ("BACK".equalsIgnoreCase(newPopularCurrency1)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(newPopularCurrency1) || "QUIT".equalsIgnoreCase(newPopularCurrency1)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else {
                if (!currencies.contains(newPopularCurrency1)) {
                    System.out.println("Invalid currency code. Please try again.\n");
                } else {
                    popularCurrencies.set(0, newPopularCurrency1);
                    break;
                }
            }
        }

        while (true) {
            System.out.print("Please specify the second popular currency: ");
            newPopularCurrency2 = scanner.nextLine().toUpperCase();
            if ("BACK".equalsIgnoreCase(newPopularCurrency2)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(newPopularCurrency2) || "QUIT".equalsIgnoreCase(newPopularCurrency2)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else if (newPopularCurrency2.equalsIgnoreCase(newPopularCurrency1)) {
                System.out.println("Each currency code must be different. Please try again.\n");
            } else {
                if (!currencies.contains(newPopularCurrency2)) {
                    System.out.println("Invalid currency code. Please try again.\n");
                } else {
                    popularCurrencies.set(1, newPopularCurrency2);
                    break;
                }
            }
        }

        while (true) {
            System.out.print("Please specify the third popular currency: ");
            newPopularCurrency3 = scanner.nextLine().toUpperCase();
            if ("BACK".equalsIgnoreCase(newPopularCurrency3)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(newPopularCurrency3) || "QUIT".equalsIgnoreCase(newPopularCurrency3)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else if (newPopularCurrency3.equalsIgnoreCase(newPopularCurrency1) || newPopularCurrency3.equalsIgnoreCase(newPopularCurrency2)) {
                System.out.println("Each currency code must be different. Please try again.\n");
            } else {
                if (!currencies.contains(newPopularCurrency3)) {
                    System.out.println("Invalid currency code. Please try again.\n");
                } else {
                    popularCurrencies.set(2, newPopularCurrency3);
                    break;
                }
            }
        }

        while (true) {
            System.out.print("Please specify the fourth popular currency: ");
            newPopularCurrency4 = scanner.nextLine().toUpperCase();
            if ("BACK".equalsIgnoreCase(newPopularCurrency4)) {
                return;
            } else if ("EXIT".equalsIgnoreCase(newPopularCurrency4) || "QUIT".equalsIgnoreCase(newPopularCurrency4)) {
                System.out.println("Exiting...");
                exitApplication();
                return;
            } else if (newPopularCurrency4.equalsIgnoreCase(newPopularCurrency1) || newPopularCurrency4.equalsIgnoreCase(newPopularCurrency2) || newPopularCurrency4.equalsIgnoreCase(newPopularCurrency3)) {
                System.out.println("Each currency code must be different. Please try again.\n");
            } else {
                if (!currencies.contains(newPopularCurrency4)) {
                    System.out.println("Invalid currency code. Please try again.\n");
                } else {
                    popularCurrencies.set(3, newPopularCurrency4);
                    break;
                }
            }
        }
        System.out.println("Update successful.");
    }

    /**
     * Removes the new currency pair that is added in the test (for testing purposes).
     */
    public void removeCurrencyNewPair(String fromCurrency, String toCurrency) {
        if (matrix.matrix.containsKey(fromCurrency)) {
            Map<String, List<List<Object>>> toCurrencyMap = matrix.matrix.get(fromCurrency);
            if (toCurrencyMap.containsKey(toCurrency)) {
                toCurrencyMap.remove(toCurrency);
                System.out.println("Removed currency pair: " + fromCurrency + " -> " + toCurrency);
                if (toCurrencyMap.isEmpty()) {
                    matrix.matrix.remove(fromCurrency);
                    System.out.println("Removed currency: " + fromCurrency + " as it has no other pairs.");
                }

                matrix.saveInToFiles("currencyData.json");
            }
        }
    }
    /**
     * Removes the rate that is added in the test (for testing purposes).
     */
    public void removeExchangeRate(String fromCurrency, String toCurrency, LocalDate date, double rate) {
        if (matrix.matrix.containsKey(fromCurrency)) {
            Map<String, List<List<Object>>> toCurrencyMap = matrix.matrix.get(fromCurrency);

            if (toCurrencyMap.containsKey(toCurrency)) {
                List<List<Object>> rateList = toCurrencyMap.get(toCurrency);

                Iterator<List<Object>> iterator = rateList.iterator();
                while (iterator.hasNext()) {
                    List<Object> rateRecord = iterator.next();
                    LocalDate recordDate = LocalDate.parse(rateRecord.get(0).toString());
                    double recordRate = (double) rateRecord.get(1);

                    if (recordDate.equals(date) && recordRate == rate) {
                        iterator.remove();
                        break;
                    }
                }
                matrix.saveInToFiles("currencyData.json");
            }
        }
    }

    /**
     * Terminates the program and exits the application.
     */
    protected void exitApplication() {
        System.exit(0);
    }

}