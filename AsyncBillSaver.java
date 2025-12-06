import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 * Asynchronous bill saver using multithreading.
 * Saves bills to file in a background thread to avoid blocking the GUI.
 */
public class AsyncBillSaver extends Thread implements BillProcessor {
    private String billContent;
    private boolean processingComplete;
    private final Object lock = new Object();

    public AsyncBillSaver(String billContent) {
        this.billContent = billContent;
        this.processingComplete = false;
        setName("AsyncBillSaver-" + System.nanoTime());
        setDaemon(false); // Non-daemon thread to ensure bill is saved before exit
    }

    @Override
    public void run() {
        try {
            Thread.sleep(500); // Simulate processing delay
            saveBill(billContent);
            synchronized (lock) {
                processingComplete = true;
            }
            System.out.println("Bill saved successfully by thread: " + Thread.currentThread().getName());
        } catch (InterruptedException e) {
            System.out.println("Bill saving interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public String generateBill() {
        return billContent;
    }
    @Override
    public void saveBill(String content) {
        try (FileWriter writer = new FileWriter("bill.txt", true)) {
            writer.write("Timestamp: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + System.lineSeparator());
            writer.write(content);
            writer.write(System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Error saving bill: " + e.getMessage());
        }
    }
    @Override
    public boolean isProcessingComplete() {
        synchronized (lock) {
            return processingComplete;
        }
    }
    /**
     * Wait for bill processing to complete.
     * @param timeoutMs timeout in milliseconds
     * @return true if completed within timeout, false otherwise
     */
    public boolean waitForCompletion(long timeoutMs) {
        try {
            this.join(timeoutMs);
            return isProcessingComplete();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
}
