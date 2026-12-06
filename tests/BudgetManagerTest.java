import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

/** Minimal tests using standard Java only (no extra testing framework). */
public class BudgetManagerTest {
   private static void require(boolean ok, String message) {
      if (!ok) { throw new AssertionError(message); }
   }

   private static void amountEquals(String expected, BigDecimal actual, String label) {
      require(new BigDecimal(expected).compareTo(actual) == 0,
         label + ": expected " + expected + " but got " + actual);
   }

   public static void main(String[] args) throws Exception {
      BudgetManager manager = new BudgetManager();
      LocalDate date = LocalDate.of(2026, 12, 6);
      manager.addTransaction(new Transaction(Transaction.Type.INCOME,
         new BigDecimal("1800.00"), "Income", "Part-time job", date));
      manager.addTransaction(new Transaction(Transaction.Type.INCOME,
         new BigDecimal("200.00"), "Income", "Freelance", date));
      manager.addTransaction(new Transaction(Transaction.Type.EXPENSE,
         new BigDecimal("650.00"), "Rent", "Housing", date));
      manager.addTransaction(new Transaction(Transaction.Type.EXPENSE,
         new BigDecimal("175.00"), "Food", "Groceries, \"special\"", date));

      amountEquals("2000.00", manager.getTotalIncome(), "income");
      amountEquals("825.00", manager.getTotalExpenses(), "expenses");
      amountEquals("1175.00", manager.getBalance(), "balance");
      require(manager.getTransactions().size() == 4, "transaction count");

      Path temp = Files.createTempFile("budget-test-", ".csv");
      try {
         manager.save(temp);
         BudgetManager reloaded = new BudgetManager();
         reloaded.load(temp);
         require(reloaded.getTransactions().size() == 4, "round-trip count");
         amountEquals("1175.00", reloaded.getBalance(), "round-trip balance");
         require(reloaded.getTransactions().get(3).getDescription().equals("Groceries, \"special\""),
            "CSV commas and quotes round-trip");

         reloaded.load(temp);
         require(reloaded.getTransactions().size() == 4, "double-load must replace, not duplicate");

         Files.writeString(temp, "bad header\n", StandardCharsets.UTF_8);
         boolean failed = false;
         try { reloaded.load(temp); }
         catch (IOException excpt) { failed = true; }
         require(failed, "invalid data should fail");
         require(reloaded.getTransactions().size() == 4, "load failure should preserve data");
      }
      finally { Files.deleteIfExists(temp); }

      boolean invalidAmountRejected = false;
      try {
         new Transaction(Transaction.Type.EXPENSE,
            new BigDecimal("0.00"), "Food", "Invalid", date);
      }
      catch (IllegalArgumentException excpt) { invalidAmountRejected = true; }
      require(invalidAmountRejected, "zero amount should be rejected");

      boolean excessPrecisionRejected = false;
      try {
         new Transaction(Transaction.Type.EXPENSE,
            new BigDecimal("3.141"), "Food", "Invalid", date);
      }
      catch (IllegalArgumentException excpt) { excessPrecisionRejected = true; }
      require(excessPrecisionRejected, "more than two decimal places should be rejected");
      boolean trailingZeroScaleRejected = false;
      try {
         new Transaction(Transaction.Type.INCOME,
            new BigDecimal("1.000"), "Income", "Invalid precision", date);
      }
      catch (IllegalArgumentException excpt) { trailingZeroScaleRejected = true; }
      require(trailingZeroScaleRejected, "three decimal digits, including trailing zeros, should be rejected");

      boolean negativeRejected = false;
      try {
         new Transaction(Transaction.Type.EXPENSE,
            new BigDecimal("-3.00"), "Food", "Invalid", date);
      }
      catch (IllegalArgumentException excpt) { negativeRejected = true; }
      require(negativeRejected, "negative amount should be rejected");

      boolean emptyDescriptionRejected = false;
      try {
         new Transaction(Transaction.Type.INCOME,
            new BigDecimal("2.00"), "Income", "   ", date);
      }
      catch (IllegalArgumentException excpt) { emptyDescriptionRejected = true; }
      require(emptyDescriptionRejected, "blank description should be rejected");

      boolean invalidQuoteRejected = false;
      try { Transaction.fromCsvRow("INCOME,2.00,Income,Unclosed \"quote,2026-12-06"); }
      catch (IllegalArgumentException excpt) { invalidQuoteRejected = true; }
      require(invalidQuoteRejected, "malformed CSV quotes should be rejected");

      System.out.println("PASS: balances, CSV round-trip, atomic saving, duplicate protection, invalid data, decimal precision and validation");
   }
}
