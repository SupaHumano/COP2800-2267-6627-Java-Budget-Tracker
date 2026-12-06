import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/** Menu and console input for the Java Budget Tracker. */
public class Main {
   private static final Path DATA_FILE = Paths.get("transactions.csv");
   private static final NumberFormat MONEY = NumberFormat.getCurrencyInstance(Locale.US);

   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      BudgetManager budget = new BudgetManager();
      intro();

      if (Files.exists(DATA_FILE)) {
         try {
            budget.load(DATA_FILE);
            success("Loaded " + budget.getTransactions().size() + " saved transactions.");
         }
         catch (IOException excpt) {
            warning("Could not auto-load data: " + excpt.getMessage());
         }
      }
      else {
         info("New budget started. No saved file found yet.");
      }

      while (true) {
         showMenu(budget);
         String choice = ask(scnr, "  Choose an option [1-7]  > ");
         if (choice == null) {
            info("Input closed. Goodbye!");
            break;
         }

         switch (choice) {
            case "1": addIncome(scnr, budget); break;
            case "2": addExpense(scnr, budget); break;
            case "3": showTransactions(budget); break;
            case "4": showBalance(budget); break;
            case "5": save(budget); break;
            case "6": load(budget); break;
            case "7":
               info("Goodbye! Select Save Data before exiting to keep recent changes.");
               return;
            default: warning("Select a number from 1 through 7.");
         }
      }
   }

   private static void intro() {
      System.out.println();
      System.out.println("  ╭──────────────────────────────────────────────────────╮");
      System.out.println("  │                                                      │");
      System.out.println("  │   B U D G E T   T R A C K E R                        │");
      System.out.println("  │   Income · Expenses · Financial clarity              │");
      System.out.println("  │                                                      │");
      System.out.println("  ╰──────────────────────────────────────────────────────╯");
      System.out.println("                    JAVA 25 · CONSOLE EDITION");
      System.out.println();
   }

   private static void section(String title) {
      System.out.println();
      System.out.println("  ── " + title + " ──────────────────────────────────────");
   }

   private static void showMenu(BudgetManager budget) {
      section("DASHBOARD");
      System.out.println("  Current balance  " + money(budget.getBalance()));
      System.out.println("  Transactions     " + budget.getTransactions().size());
      System.out.println();
      System.out.println("  1   Add Income        2   Add Expense");
      System.out.println("  3   View Transactions 4   View Balance");
      System.out.println("  5   Save Data         6   Load Data");
      System.out.println("  7   Exit");
      System.out.println();
   }

   /** Reads a whole line so descriptions may contain spaces. */
   private static String ask(Scanner scnr, String prompt) {
      System.out.print(prompt);
      return scnr.hasNextLine() ? scnr.nextLine().trim() : null;
   }

   private static String required(Scanner scnr, String label) {
      while (true) {
         String input = ask(scnr, "  " + label + " > ");
         if (input == null) { throw new IllegalStateException("Input ended."); }
         if (!input.isEmpty()) { return input; }
         warning(label + " cannot be blank.");
      }
   }

   private static BigDecimal readAmount(Scanner scnr) {
      while (true) {
         String input = required(scnr, "Amount (e.g. 125.50)");
         try {
            BigDecimal value = new BigDecimal(input);
            if (value.scale() <= 2 && value.compareTo(BigDecimal.ZERO) > 0) {
               return value.setScale(2, RoundingMode.UNNECESSARY);
            }
         }
         catch (NumberFormatException | ArithmeticException excpt) {
            // A friendly validation message is shown below.
         }
         warning("Enter a positive number with no more than two decimal places.");
      }
   }

   private static LocalDate readDate(Scanner scnr) {
      while (true) {
         String input = ask(scnr, "  Date [YYYY-MM-DD, blank = today] > ");
         if (input == null) { throw new IllegalStateException("Input ended."); }
         if (input.isEmpty()) { return LocalDate.now(); }
         try { return LocalDate.parse(input); }
         catch (DateTimeParseException excpt) {
            warning("Enter a valid date such as 2026-12-06, or press Enter for today.");
         }
      }
   }

   private static void addIncome(Scanner scnr, BudgetManager budget) {
      section("ADD INCOME");
      try {
         BigDecimal amount = readAmount(scnr);
         String description = required(scnr, "Description");
         LocalDate date = readDate(scnr);
         budget.addTransaction(new Transaction(Transaction.Type.INCOME,
            amount, "Income", description, date));
         success("Income added: +" + money(amount));
      }
      catch (IllegalStateException excpt) { warning(excpt.getMessage()); }
   }

   private static void addExpense(Scanner scnr, BudgetManager budget) {
      section("ADD EXPENSE");
      try {
         BigDecimal amount = readAmount(scnr);
         String category = required(scnr, "Category (Food, Rent, etc.)");
         String description = required(scnr, "Description");
         LocalDate date = readDate(scnr);
         budget.addTransaction(new Transaction(Transaction.Type.EXPENSE,
            amount, category, description, date));
         success("Expense added: -" + money(amount));
      }
      catch (IllegalStateException excpt) { warning(excpt.getMessage()); }
   }

   private static void showTransactions(BudgetManager budget) {
      section("TRANSACTION HISTORY");
      List<Transaction> transactions = budget.getTransactions();
      if (transactions.isEmpty()) {
         info("No transactions recorded yet.");
         return;
      }
      for (int i = 0; i < transactions.size(); ++i) {
         Transaction item = transactions.get(i);
         String sign = item.getType() == Transaction.Type.INCOME ? "+" : "-";
         System.out.printf(Locale.US, "  %02d  %s  %-7s  %s%s%n",
            i + 1, item.getDate(), item.getType(), sign, money(item.getAmount()));
         System.out.println("      Category: " + item.getCategory());
         System.out.println("      Details:  " + item.getDescription());
         System.out.println();
      }
   }

   private static void showBalance(BudgetManager budget) {
      section("BALANCE SUMMARY");
      System.out.println("  Total income     +" + money(budget.getTotalIncome()));
      System.out.println("  Total expenses   -" + money(budget.getTotalExpenses()));
      System.out.println("  ───────────────────────────────────");
      System.out.println("  Remaining balance " + money(budget.getBalance()));
   }

   private static void save(BudgetManager budget) {
      try {
         budget.save(DATA_FILE);
         success("Saved " + budget.getTransactions().size() + " transactions to " + DATA_FILE + ".");
      }
      catch (IOException excpt) { warning("Save failed: " + excpt.getMessage()); }
   }

   private static void load(BudgetManager budget) {
      try {
         budget.load(DATA_FILE);
         success("Loaded " + budget.getTransactions().size() + " transactions from " + DATA_FILE + ".");
      }
      catch (IOException excpt) { warning("Load failed: " + excpt.getMessage()); }
   }

   private static String money(BigDecimal value) { return MONEY.format(value); }
   private static void success(String msg) { System.out.println("  ✓ " + msg); }
   private static void warning(String msg) { System.out.println("  ! " + msg); }
   private static void info(String msg) { System.out.println("  · " + msg); }
}