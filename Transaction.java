import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;

/** Represents one income or expense entry in the budget. */
public final class Transaction {
   public enum Type { INCOME, EXPENSE }

   private final Type type;
   private final BigDecimal amount;
   private final String category;
   private final String description;
   private final LocalDate date;

   public Transaction(Type type, BigDecimal amount, String category,
                      String description, LocalDate date) {
      if (type == null || amount == null || date == null) {
         throw new IllegalArgumentException("Type, amount and date are required.");
      }
      if (amount.compareTo(BigDecimal.ZERO) <= 0) {
         throw new IllegalArgumentException("Amount must be greater than zero.");
      }
      try {
         this.amount = amount.setScale(2, RoundingMode.UNNECESSARY);
      }
      catch (ArithmeticException excpt) {
         throw new IllegalArgumentException("Amount must have no more than 2 decimal places.");
      }
      this.type = type;
      this.category = validateText(category, "Category");
      this.description = validateText(description, "Description");
      this.date = date;
   }

   private static String validateText(String value, String fieldName) {
      if (value == null || value.trim().isEmpty()) {
         throw new IllegalArgumentException(fieldName + " cannot be blank.");
      }
      if (value.contains("\n") || value.contains("\r")) {
         throw new IllegalArgumentException(fieldName + " must be on one line.");
      }
      return value.trim();
   }

   public Type getType() { return type; }
   public BigDecimal getAmount() { return amount; }
   public String getCategory() { return category; }
   public String getDescription() { return description; }
   public LocalDate getDate() { return date; }

   /** Standard CSV quoting supports commas and double quotes in user text. */
   private static String escapeCsv(String value) {
      if (value.contains(",") || value.contains("\"") || value.contains("\t")) {
         return "\"" + value.replace("\"", "\"\"") + "\"";
      }
      return value;
   }

   public String toCsvRow() {
      return type.name() + "," + amount.toPlainString() + ","
         + escapeCsv(category) + "," + escapeCsv(description) + "," + date;
   }

   /** Parses one data row; errors are handled by BudgetManager.load(). */
   public static Transaction fromCsvRow(String line) {
      ArrayList<String> columns = new ArrayList<String>();
      StringBuilder current = new StringBuilder();
      boolean inQuotes = false;
      boolean closedQuotedField = false;

      for (int i = 0; i < line.length(); ++i) {
         char ch = line.charAt(i);
         if (ch == '"') {
            if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
               current.append('"');
               ++i;
            }
            else if (inQuotes) {
               inQuotes = false;
               closedQuotedField = true;
            }
            else if (current.length() == 0 && !closedQuotedField) {
               inQuotes = true;
            }
            else {
               throw new IllegalArgumentException("Invalid CSV quote placement.");
            }
         }
         else if (ch == ',' && !inQuotes) {
            columns.add(current.toString());
            current.setLength(0);
            closedQuotedField = false;
         }
         else {
            if (closedQuotedField) {
               throw new IllegalArgumentException("Unexpected text after closing quote.");
            }
            current.append(ch);
         }
      }
      if (inQuotes) {
         throw new IllegalArgumentException("Unclosed quoted field.");
      }
      columns.add(current.toString());
      if (columns.size() != 5) {
         throw new IllegalArgumentException("Expected 5 CSV columns.");
      }

      try {
         return new Transaction(Type.valueOf(columns.get(0)),
            new BigDecimal(columns.get(1)), columns.get(2),
            columns.get(3), LocalDate.parse(columns.get(4)));
      }
      catch (RuntimeException excpt) {
         throw new IllegalArgumentException("Invalid transaction values: " + excpt.getMessage(), excpt);
      }
   }
}