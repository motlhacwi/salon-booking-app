
package jay.ac;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    public String name;
    public String service;
    public double price;
    public LocalDateTime time;
    public boolean completed ;  // New field

    public Customer(String name, String service, double price, LocalDateTime time) {
        this.name = name;
        this.service = service;
        this.price = price;
        this.time = time;
    }
    public String getName() { return name; }
    public String getService() { return service; }
    public double getPrice() { return price; }
    public LocalDateTime getTime() { return time; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

   
    @Override
    public String toString() {
        String dateStr = time.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        return (completed ? "[completed] " : "[ ] ") + name + " - " + service + " (R" + price + ") on " + dateStr;
    }
}
