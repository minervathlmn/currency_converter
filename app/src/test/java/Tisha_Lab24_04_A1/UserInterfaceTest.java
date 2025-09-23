package Tisha_Lab24_04_A1;

import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDate;
import java.util.*;
import org.junit.Before;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class UserInterfaceTest {

    private UserInterface ui;
    private final ByteArrayOutputStream out = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
//    private List<String> addedCurrencies;

    @Before
    public void setUp() {
        System.setOut(new PrintStream(out));

        ui = new UserInterface() {
            @Override
            protected void exitApplication() {
                ui.setTestMode(true);
                System.out.println("Simulated exit.");
            }
        };
    }

    @After
    public void tearDown() {
        System.setOut(originalOut);
        ui.removeCurrencyNewPair("AUD", "HKD");
        ui.removeCurrencyNewPair("HKD", "AUD");
        ui.removeExchangeRate("AUD", "USD", LocalDate.now(), 0.67);
    }

    // simulate user input
    private void simulateUserInput(String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        ui.setScanner(new Scanner(System.in));
    }


    /*  test welcome message */

    @Test
    public void testWelcome() {
        ui.setTestMode(true);  // Activate test mode
        ui.welcome();

        String output = out.toString();

        assertTrue(output.contains("Hi! Welcome to our currency converter."));
    }


    /*  test exit, admin, user, invalid */

    @Test
    public void testSetUserType_Exit() {
        simulateUserInput("exit\n"); // simulate admin input "Y"
        ui.set_userType();

        String output = out.toString();

        assertTrue(output.contains("Are you an admin? (Y/N): "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testSetUserType_Quit() {
        simulateUserInput("quit\n"); // simulate admin input "Y"
        ui.set_userType();

        String output = out.toString();

        assertTrue(output.contains("Are you an admin? (Y/N): "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testSetUserType_Admin_Y() {
        simulateUserInput("Y\n"); // simulate admin input "Y"
        ui.set_userType();

        String output = out.toString();

        assertTrue(output.contains("Are you an admin? (Y/N): "));
        assertEquals("Admin", ui.get_userType());
    }

    @Test
    public void testSetUserType_Admin_Yes() {
        simulateUserInput("YES\n"); // simulate admin input "Y"
        ui.set_userType();

        String output = out.toString();

        assertTrue(output.contains("Are you an admin? (Y/N): "));
        assertEquals("Admin", ui.get_userType());
    }

    @Test
    public void testSetUserType_User_N() {
        simulateUserInput("N\n"); // simulate user input "N"
        ui.set_userType();

        String output = out.toString();

        assertTrue(output.contains("Are you an admin? (Y/N): "));
        assertEquals("User", ui.get_userType());
    }

    @Test
    public void testSetUserType_User_No() {
        simulateUserInput("NO\n"); // simulate user input "N"
        ui.set_userType();

        String output = out.toString();

        assertTrue(output.contains("Are you an admin? (Y/N): "));
        assertEquals("User", ui.get_userType());
    }

    @Test
    public void testSetUserType_Invalid() {
        simulateUserInput("SOFT2412\nexit\n"); // simulate invalid user input & exit
        ui.set_userType();

        String output = out.toString();

        assertTrue(output.contains("Are you an admin? (Y/N): "));
        assertTrue(output.contains("Sorry, that is not a valid type of user."));
    }


    /*  test display admin, display user */

    @Test
    public void testDisplayFunctions_Admin() {
        ui.displayFunctions(7);

        String output = out.toString();

        assertTrue(output.contains("1. Convert money"));
        assertTrue(output.contains("2. Display most popular currencies"));
        assertTrue(output.contains("3. Summary of the conversion rates"));
        assertTrue(output.contains("4. Add new currency types"));
        assertTrue(output.contains("5. Add new exchange rates"));
        assertTrue(output.contains("6. Update popular currencies"));
        assertTrue(output.contains("7. Exit"));
    }


    @Test
    public void testDisplayFunctions_User() {
        ui.displayFunctions(4);

        String output = out.toString();

        assertTrue(output.contains("1. Convert money"));
        assertTrue(output.contains("2. Display most popular currencies"));
        assertTrue(output.contains("3. Summary of the conversion rates"));
        assertTrue(output.contains("4. Exit"));
    }


    /*  test execute back, execute exit,
     *  execute function 1, execute function 2, execute function 3,
     *  execute function 4, execute function 5, execute function 6 */

    @Test
    public void testExecuteFunction_Back() {
        simulateUserInput("back\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
    }

    @Test
    public void testExecuteFunction_Exit() {
        simulateUserInput("exit\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testExecuteFunction_Quit() {
        simulateUserInput("quit\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testExecuteFunction_1() {
        simulateUserInput("1\nback\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Enter the amount of money: "));
    }

    @Test
    public void testExecuteFunction_2() {
        simulateUserInput("2\nback\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Displaying most popular currencies..."));
    }

    @Test
    public void testExecuteFunction_3() {
        simulateUserInput("3\nback\n");
        ui.setTestMode(true);
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Enter the currency code: "));
    }

    @Test
    public void testExecuteFunction_4() {
        simulateUserInput("4\nback\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Enter new currency code: "));
    }

    @Test
    public void testExecuteFunction_5() {
        simulateUserInput("5\nback\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Enter currency code (FROM): "));
    }

    @Test
    public void testExecuteFunction_6() {
        simulateUserInput("6\nback\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Please specify the first popular currency: "));
    }
    @Test
    public void testExecuteFunction_7() {
        simulateUserInput("7\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testExecuteFunction_User_4() {
        simulateUserInput("N\n4\n");
        ui.set_userType();
        ui.executeFunction();

        String output = out.toString();

        assertEquals("User", ui.get_userType());
        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testExecuteFunction_User_5() {
        simulateUserInput("N\n5\nback\n");
        ui.set_userType();
        ui.executeFunction();

        String output = out.toString();

        assertEquals("User", ui.get_userType());
        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Invalid option. You do not have the access to this function."));
    }

    @Test
    public void testExecuteFunction_Invalid() {
        simulateUserInput("SOFT2412\nback\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Invalid input. Please enter a number."));
    }

    @Test
    public void testExecuteFunction_InvalidNumber() {
        simulateUserInput("9\nback\n");
        ui.executeFunction();

        String output = out.toString();

        assertTrue(output.contains("Enter your choice: "));
        assertTrue(output.contains("Invalid option."));
    }


    /*  test convert money */

    @Test
    public void testConvertMoney_AmountExit() {
        simulateUserInput("exit\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the amount of money:"));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testConvertMoney_AmountQuit() {
        simulateUserInput("quit\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the amount of money:"));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testConvertMoney_AmountInvalid() {
        simulateUserInput("SOFT2412\nback\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the amount of money:"));
        assertTrue(output.contains("Invalid input. Please enter a number."));
    }

    @Test
    public void testConvertMoney_AmountInvalidNumber() {
        simulateUserInput("-100\nback\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the amount of money:"));
        assertTrue(output.contains("Invalid input. Please enter a positive number."));
    }

    @Test
    public void testConvertMoney_Amount_FromBack() {
        simulateUserInput("100\nback\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the current currency code: "));
    }

    @Test
    public void testConvertMoney_Amount_FromExit() {
        simulateUserInput("100\nexit\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the current currency code: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testConvertMoney_Amount_FromQuit() {
        simulateUserInput("100\nquit\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the current currency code: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testConvertMoney_Amount_FromInvalid() {
        simulateUserInput("100\nSOFT2412\nback\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the current currency code: "));
        assertTrue(output.contains("Invalid currency code. Please try again."));
    }

    @Test
    public void testConvertMoney_Amount_From_ToBack() {
        simulateUserInput("100\nAUD\nback\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the desired currency code: "));
    }

    @Test
    public void testConvertMoney_Amount_From_ToExit() {
        simulateUserInput("100\nAUD\nexit\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the desired currency code: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testConvertMoney_Amount_From_ToQuit() {
        simulateUserInput("100\nAUD\nquit\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the desired currency code: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testConvertMoney_Amount_From_ToFrom() {
        simulateUserInput("100\nAUD\nAUD\nback\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the desired currency code: "));
        assertTrue(output.contains("Target currency and current currency must be different. Please try again."));
    }

    @Test
    public void testConvertMoney_Amount_From_ToInvalid() {
        simulateUserInput("100\nAUD\nSOFT2412\nback\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Enter the desired currency code: "));
        assertTrue(output.contains("Invalid currency code. Please try again."));
    }

    @Test
    public void testConvertMoney_Amount_From_To() {
        simulateUserInput("100\nAUD\nUSD\n");
        ui.convertMoney();

        String output = out.toString();

        assertTrue(output.contains("Converted amount: "));
    }


    /*  test display popular */

    @Test
    public void testDisplayPopular() {
        ui.displayPopular();

        String output = out.toString();

        assertTrue(output.contains("Displaying most popular currencies..."));
    }


    /*  test summary */

    @Test
    public void testSummary_FromExit() {
        simulateUserInput("exit\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the currency code:"));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testSummary_FromQuit() {
        simulateUserInput("quit\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the currency code:"));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testSummary_FromInvalid() {
        simulateUserInput("SOFT2412\nback\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the currency code:"));
        assertTrue(output.contains("Invalid currency code. Please try again."));
    }

    @Test
    public void testSummary_From_ToBack() {
        simulateUserInput("AUD\nback\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the currency code: "));
    }

    @Test
    public void testSummary_From_ToExit() {
        simulateUserInput("AUD\nexit\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the currency code: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testSummary_From_ToQuit() {
        simulateUserInput("AUD\nquit\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the currency code: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testSummary_From_ToFrom() {
        simulateUserInput("AUD\nAUD\nback\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the currency code: "));
        assertTrue(output.contains("Target currency and current currency must be different. Please try again."));
    }

    @Test
    public void testSummary_From_ToInvalid() {
        simulateUserInput("AUD\nSOFT2412\nback\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the currency code: "));
        assertTrue(output.contains("Invalid currency code. Please try again."));
    }

    @Test
    public void testSummary_From_To_StartBack() {
        simulateUserInput("AUD\nUSD\nback\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the start date (YYYY-MM-DD): "));
    }

    @Test
    public void testSummary_From_To_StartExit() {
        simulateUserInput("AUD\nUSD\nexit\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the start date (YYYY-MM-DD): "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testSummary_From_To_StartQuit() {
        simulateUserInput("AUD\nUSD\nquit\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the start date (YYYY-MM-DD): "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testSummary_From_To_StartInvalid() {
        simulateUserInput("AUD\nUSD\n11-09-2024\nback\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the start date (YYYY-MM-DD): "));
        assertTrue(output.contains("Invalid date format. Please enter the date in YYYY-MM-DD format."));
    }

    @Test
    public void testSummary_From_To_Start_EndBack() {
        simulateUserInput("AUD\nUSD\n2024-09-01\nback\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the end date (YYYY-MM-DD): "));
    }

    @Test
    public void testSummary_From_To_Start_EndExit() {
        simulateUserInput("AUD\nUSD\n2024-09-01\nexit\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the end date (YYYY-MM-DD): "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testSummary_From_To_Start_EndQuit() {
        simulateUserInput("AUD\nUSD\n2024-09-01\nquit\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the end date (YYYY-MM-DD): "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testSummary_From_To_Start_EndInvalid() {
        simulateUserInput("AUD\nUSD\n2024-09-01\n11-09-2024\nback\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Enter the end date (YYYY-MM-DD): "));
        assertTrue(output.contains("Invalid date format. Please enter the date in YYYY-MM-DD format."));
    }
    @Test
    public void testSummary_From_To_Start_End() {
        simulateUserInput("AUD\nUSD\n2024-09-01\n2024-09-11\n");
        ui.summary();

        String output = out.toString();

        assertTrue(output.contains("Displaying summary of conversion rates..."));
    }


    /*  test add currency */

    @Test
    public void testAddCurrency_NewExit() {
        simulateUserInput("exit\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter new currency code: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddCurrency_NewQuit() {
        simulateUserInput("quit\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter new currency code: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddCurrency_NewInvalid() {
        simulateUserInput("AUD\nback\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter new currency code: "));
        assertTrue(output.contains("Currency already exists."));
    }

    @Test
    public void testAddCurrency_New_ToRateBack() {
        simulateUserInput("IDR\nback\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter initial exchange rates..."));
    }

    @Test
    public void testAddCurrency_New_ToRateExit() {
        simulateUserInput("IDR\nexit\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter initial exchange rates..."));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddCurrency_New_ToRateQuit() {
        simulateUserInput("IDR\nquit\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter initial exchange rates..."));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddCurrency_New_ToRateInvalid() {
        simulateUserInput("IDR\nSOFT2412\nback\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter initial exchange rates..."));
        assertTrue(output.contains("Invalid input. Please enter a valid number."));
    }

    @Test
    public void testAddCurrency_New_ToRateInvalidNumber() {
        simulateUserInput("IDR\n-100\nback\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter initial exchange rates..."));
        assertTrue(output.contains("Invalid input. Please enter a positive number."));
    }

    @Test
    public void testAddCurrency_New_ToRate_FromRateBack() {
        simulateUserInput("HKD\n0.000097\nback\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter initial exchange rates..."));
    }

    @Test
    public void testAddCurrency_New_ToRate_FromRateExit() {
        simulateUserInput("HKD\n0.000097\nexit\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter initial exchange rates..."));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }
    @Test
    public void testAddCurrency_New_ToRate_FromRateQuit() {
        simulateUserInput("HKD\n0.000097\nquit\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter initial exchange rates..."));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddCurrency_New_ToRate_FromRateInvalid() {
        simulateUserInput("HKD\n0.000097\nSOFT2412\nback\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter initial exchange rates..."));
        assertTrue(output.contains("Invalid input. Please enter a valid number."));
    }

    @Test
    public void testAddCurrency_New_ToRate_FromRateInvalidNumber() {
        simulateUserInput("HKD\n0.000097\n-100\nback\n");
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("Enter initial exchange rates..."));
        assertTrue(output.contains("Invalid input. Please enter a positive number."));
    }

    @Test
    public void testAddCurrency_New_ToRate_FromRate() {
        simulateUserInput("HKD\n0.000097\n10246.75\nback\n");
        ui.setTestMode(true);
        ui.add_currency();

        String output = out.toString();

        assertTrue(output.contains("HKD has been added successfully."));
    }


    /*  test add exchange rate */

    @Test
    public void testAddExchangeRate_FromExit() {
        simulateUserInput("exit\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter currency code (FROM): "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddExchangeRate_FromQuit() {
        simulateUserInput("quit\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter currency code (FROM): "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddExchangeRate_FromInvalid() {
        simulateUserInput("IDR\nback\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter currency code (FROM): "));
        assertTrue(output.contains("Invalid currency code. Please try again."));
    }

    @Test
    public void testAddExchangeRate_From_ToBack() {
        simulateUserInput("AUD\nback\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter currency code (TO): "));
    }

    @Test
    public void testAddExchangeRate_From_ToExit() {
        simulateUserInput("AUD\nexit\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter currency code (TO): "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddExchangeRate_From_ToQuit() {
        simulateUserInput("AUD\nquit\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter currency code (TO): "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddExchangeRate_From_ToFrom() {
        simulateUserInput("AUD\nAUD\nback\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter currency code (TO): "));
        assertTrue(output.contains("Target currency and current currency must be different. Please try again."));
    }

    @Test
    public void testAddExchangeRate_From_ToInvalid() {
        simulateUserInput("AUD\nSOFT2412\nback\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter currency code (TO): "));
        assertTrue(output.contains("Invalid currency code. Please try again."));
    }

    @Test
    public void testAddExchangeRate_From_To_RateBack() {
        simulateUserInput("AUD\nUSD\nback\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter exchange rate from "));
    }

    @Test
    public void testAddExchangeRate_From_To_RateExit() {
        simulateUserInput("AUD\nUSD\nexit\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter exchange rate from "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddExchangeRate_From_To_RateQuit() {
        simulateUserInput("AUD\nUSD\nquit\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter exchange rate from "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testAddExchangeRate_From_To_RateInvalid() {
        simulateUserInput("AUD\nUSD\nSOFT2412\nback\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter exchange rate from "));
        assertTrue(output.contains("Invalid input. Please enter a valid number."));
    }

    @Test
    public void testAddExchangeRate_From_To_RateInvalidNumber() {
        simulateUserInput("AUD\nUSD\n-100\nback\n");
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Enter exchange rate from "));
        assertTrue(output.contains("Invalid input. Please enter a positive number."));
    }

    @Test
    public void testAddExchangeRate_From_To_Rate() {
        simulateUserInput("AUD\nUSD\n0.67\n");
        ui.setTestMode(true);
        ui.add_exchangeRate();

        String output = out.toString();

        assertTrue(output.contains("Exchange rate added: "));
    }

    /*  test update popular currencies */

    @Test
    public void testUpdatePopularCurrencies_1Exit() {
        simulateUserInput("exit\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the first popular currency: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testUpdatePopularCurrencies_1Quit() {
        simulateUserInput("quit\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the first popular currency: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testUpdatePopularCurrencies_1Invalid() {
        simulateUserInput("IDR\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the first popular currency: "));
        assertTrue(output.contains("Invalid currency code. Please try again."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2Back() {
        simulateUserInput("AUD\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the second popular currency: "));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2Exit() {
        simulateUserInput("AUD\nexit\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the second popular currency: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2Quit() {
        simulateUserInput("AUD\nquit\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the second popular currency: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2Dupe1() {
        simulateUserInput("AUD\nAUD\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the second popular currency: "));
        assertTrue(output.contains("Each currency code must be different. Please try again."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2Invalid() {
        simulateUserInput("AUD\nSOFT2412\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the second popular currency: "));
        assertTrue(output.contains("Invalid currency code. Please try again."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3Back() {
        simulateUserInput("AUD\nUSD\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the third popular currency: "));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3Exit() {
        simulateUserInput("AUD\nUSD\nexit\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the third popular currency: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3Quit() {
        simulateUserInput("AUD\nUSD\nquit\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the third popular currency: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3Dupe1() {
        simulateUserInput("AUD\nUSD\nAUD\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the third popular currency: "));
        assertTrue(output.contains("Each currency code must be different. Please try again."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3Dupe2() {
        simulateUserInput("AUD\nUSD\nUSD\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the third popular currency: "));
        assertTrue(output.contains("Each currency code must be different. Please try again."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3Invalid() {
        simulateUserInput("AUD\nUSD\nSOFT2412\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the third popular currency: "));
        assertTrue(output.contains("Invalid currency code. Please try again."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3_4Back() {
        simulateUserInput("AUD\nUSD\nNZD\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the fourth popular currency: "));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3_4Exit() {
        simulateUserInput("AUD\nUSD\nNZD\nexit\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the fourth popular currency: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3_4Quit() {
        simulateUserInput("AUD\nUSD\nNZD\nquit\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the fourth popular currency: "));
        assertTrue(output.contains("Exiting..."));
        assertTrue(output.contains("Simulated exit."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3_4Dupe1() {
        simulateUserInput("AUD\nUSD\nNZD\nAUD\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the fourth popular currency: "));
        assertTrue(output.contains("Each currency code must be different. Please try again."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3_4Dupe2() {
        simulateUserInput("AUD\nUSD\nNZD\nUSD\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the fourth popular currency: "));
        assertTrue(output.contains("Each currency code must be different. Please try again."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3_4Dupe3() {
        simulateUserInput("AUD\nUSD\nNZD\nNZD\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the fourth popular currency: "));
        assertTrue(output.contains("Each currency code must be different. Please try again."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3_4Invalid() {
        simulateUserInput("AUD\nUSD\nNZD\nSOFT2412\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Please specify the fourth popular currency: "));
        assertTrue(output.contains("Invalid currency code. Please try again."));
    }

    @Test
    public void testUpdatePopularCurrencies_1_2_3_4() {
        simulateUserInput("AUD\nUSD\nNZD\nEUR\nback\n");
        ui.updatePopularCurrencies();

        String output = out.toString();

        assertTrue(output.contains("Update successful."));
    }


    @Test
    public void testFull() {
        simulateUserInput("Y\n6\nAUD\nUSD\nNZD\nEUR\nexit\nexit\n");
        ui.welcome();

        String output = out.toString();

        assertTrue(output.contains("Returning to the main menu..."));
    }

}