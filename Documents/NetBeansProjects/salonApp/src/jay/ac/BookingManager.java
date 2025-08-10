
package jay.ac;


import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookingManager {

    private List<Customer> allBookings;
    private static final String DATA_FILE = System.getProperty("user.home") + "/bookings.ser";

    public BookingManager() {
        allBookings = new ArrayList<>();
        loadBookingsFromFile();
    }

    public List<Customer> getAllBookings() {
        return allBookings;
    }

    public void addBooking(Customer customer) {
        allBookings.add(customer);
        saveBookingsToFile();
    }

    public void cancelBooking(Customer customer) {
        allBookings.remove(customer);
        saveBookingsToFile();
    }

    public void markAsCompleted(Customer customer) {
        customer.setCompleted(true);
        saveBookingsToFile();
    }

    public void clearAllData() {
        allBookings.clear();
        File file = new File(DATA_FILE);
        if (file.exists() && !file.delete()) {
            System.err.println("Failed to delete data file.");
        }
    }

    public double getRevenueForDay(LocalDateTime day) {
        return allBookings.stream()
                .filter(c -> c.isCompleted() && c.getTime().toLocalDate().equals(day.toLocalDate()))
                .mapToDouble(Customer::getPrice)
                .sum();
    }

    public double getRevenueForMonth(LocalDateTime month) {
        return allBookings.stream()
                .filter(c -> c.isCompleted() &&
                        c.getTime().getYear() == month.getYear() &&
                        c.getTime().getMonth() == month.getMonth())
                .mapToDouble(Customer::getPrice)
                .sum();
    }

    public double getRevenueForYear(LocalDateTime year) {
        return allBookings.stream()
                .filter(c -> c.isCompleted() &&
                        c.getTime().getYear() == year.getYear())
                .mapToDouble(Customer::getPrice)
                .sum();
    }

    @SuppressWarnings("unchecked")
    private void loadBookingsFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            allBookings = (List<Customer>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            allBookings = new ArrayList<>();
        }
    }

    private void saveBookingsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(allBookings);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
