import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Stores transactions, calculates balances, and persists the data to CSV. */
public final class BudgetManager {
   private static final String CSV_HEADER = "type,amount,category,description,date";
   private final ArrayList<Transaction> transactions = new ArrayList<Transaction>();

   public void addTransaction(Transaction transaction) {
      if (transaction == null) {
         throw new IllegalArgumentException("Transaction cannot be null.");
      }
      transactions.add(transaction);
   }

   public List<Transaction> getTransactions() {
      return Collections.unmodifiableList(transactions);
   }

   public BigDecimal getTotalIncome() {
      BigDecimal total = BigDecimal.ZERO;
      for (Transaction transaction : transactions) {
         if (transaction.getType() == Transaction.Type.INCOME) {
            total = total.add(transaction.getAmount());
         }
      }
      return total;
   }

   public BigDecimal getTotalExpenses() {
      BigDecimal total = BigDecimal.ZERO;
      for (Transaction transaction : transactions) {
         if (transaction.getType() == Transaction.Type.EXPENSE) {
            total = total.add(transaction.getAmount());
         }
      }
      return total;
   }

   public BigDecimal getBalance() {
      return getTotalIncome().subtract(getTotalExpenses());
   }

   /** Write to a temporary file before replacing saved data. */
   public void save(Path file) throws IOException {
      Path destination = file.toAbsolutePath();
      Path temporary = Files.createTempFile(destination.getParent(), "budget-", ".tmp");
      try {
         try (BufferedWriter writer = Files.newBufferedWriter(temporary, StandardCharsets.UTF_8)) {
            writer.write(CSV_HEADER);
            writer.newLine();
            for (Transaction transaction : transactions) {
               writer.write(transaction.toCsvRow());
               writer.newLine();
            }
         }
         try {
            Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING,
               StandardCopyOption.ATOMIC_MOVE);
         }
         catch (AtomicMoveNotSupportedException excpt) {
            Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING);
         }
      }
      finally {
         Files.deleteIfExists(temporary);
      }
   }

   /** All-or-nothing load: bad input never deletes current in-memory data. */
   public void load(Path file) throws IOException {
      ArrayList<Transaction> loaded = new ArrayList<Transaction>();
      try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
         String header = reader.readLine();
         if (!CSV_HEADER.equals(header)) {
            throw new IOException("Unrecognized file header. Expected: " + CSV_HEADER);
         }
         String line;
         int lineNumber = 1;
         while ((line = reader.readLine()) != null) {
            ++lineNumber;
            try {
               loaded.add(Transaction.fromCsvRow(line));
            }
            catch (IllegalArgumentException excpt) {
               throw new IOException("Invalid data at line " + lineNumber + ": " + excpt.getMessage(), excpt);
            }
         }
      }
      transactions.clear();
      transactions.addAll(loaded);
   }
}