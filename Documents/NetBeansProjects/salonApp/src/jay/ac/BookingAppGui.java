
package jay.ac;



import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class BookingAppGui extends JFrame {

    private BookingManager bookingManager;
    private DefaultListModel<Customer> bookingListModel;
    private JList<Customer> bookingList;

    private JTextField nameField;
    private JComboBox<String> serviceComboBox;
    private Map<String, Double> services;

    private JLabel dailyRevenueLabel;
    private JLabel monthlyRevenueLabel;
    private JLabel yearlyRevenueLabel;

    private JButton addButton;
    private JButton cancelButton;
    private JButton completeButton;
    private JButton clearDataButton;

    public BookingAppGui() {
        bookingManager = new BookingManager();

        setTitle("Salon Booking System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 650);
        setLocationRelativeTo(null);

        services = new HashMap<>();
        services.put("Haircut", 30.0);
        services.put("Mohawck", 30.0);
        services.put("Chichaskop", 25.0);
        services.put("Lay's cut", 30.0);
        services.put("Beard", 10.0);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Set window icon
        java.net.URL iconURL = getClass().getResource("/jay/ac/images/salonlogo.png");
        if (iconURL != null) {
            ImageIcon icon = new ImageIcon(iconURL);
            setIconImage(icon.getImage());
        } else {
            System.err.println("Icon image not found! Check your resource path.");
        }

        // Banner Image Panel
        JPanel bannerPanel = new JPanel();
        bannerPanel.setLayout(new BoxLayout(bannerPanel, BoxLayout.Y_AXIS));
        bannerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        try {
            java.net.URL bannerURL = getClass().getResource("/jay/ac/images/image.jpg");
            if (bannerURL != null) {
                ImageIcon originalIcon = new ImageIcon(bannerURL);
                Image scaledImage = originalIcon.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
                ImageIcon resizedIcon = new ImageIcon(scaledImage);
                JLabel imageLabel = new JLabel(resizedIcon);
                imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                bannerPanel.add(imageLabel);
            } else {
                throw new Exception("Banner image not found.");
            }
        } catch (Exception e) {
            System.err.println("Error loading banner image: " + e.getMessage());
            JLabel placeholder = new JLabel("[Banner Image Not Found]", SwingConstants.CENTER);
            placeholder.setFont(new Font("SansSerif", Font.ITALIC, 14));
            placeholder.setForeground(Color.GRAY);
            placeholder.setAlignmentX(Component.CENTER_ALIGNMENT);
            bannerPanel.add(placeholder);
        }

        mainPanel.add(bannerPanel);

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Booking"));

        inputPanel.add(new JLabel("Customer Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Service:"));
        serviceComboBox = new JComboBox<>(services.keySet().toArray(new String[0]));
        inputPanel.add(serviceComboBox);

        addButton = new JButton("Add Booking");
        inputPanel.add(addButton);

        cancelButton = new JButton("Cancel Booking");
        inputPanel.add(cancelButton);

        completeButton = new JButton("Mark as Completed");
        inputPanel.add(completeButton);

        clearDataButton = new JButton("Clear All Data");
        clearDataButton.setBackground(Color.RED);
        clearDataButton.setForeground(Color.WHITE);
        inputPanel.add(clearDataButton);

        mainPanel.add(inputPanel);

        // Booking list
        bookingListModel = new DefaultListModel<>();
        bookingList = new JList<>(bookingListModel);
        bookingList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookingList.setVisibleRowCount(10);
        bookingList.setFixedCellHeight(30);

        JScrollPane scrollPane = new JScrollPane(bookingList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Current Bookings"));
        scrollPane.setPreferredSize(new Dimension(450, 150));
        mainPanel.add(scrollPane);

        // Revenue panel
        JPanel revenuePanel = new JPanel(new GridLayout(3, 1));
        revenuePanel.setBorder(BorderFactory.createTitledBorder("Revenue Summary"));

        dailyRevenueLabel = new JLabel("Today's Revenue: R0.00");
        monthlyRevenueLabel = new JLabel("This Month's Revenue: R0.00");
        yearlyRevenueLabel = new JLabel("This Year's Revenue: R0.00");

        dailyRevenueLabel.setForeground(Color.RED.darker());
        monthlyRevenueLabel.setForeground(Color.RED.darker());
        yearlyRevenueLabel.setForeground(Color.RED.darker());

        revenuePanel.add(dailyRevenueLabel);
        revenuePanel.add(monthlyRevenueLabel);
        revenuePanel.add(yearlyRevenueLabel);

        mainPanel.add(revenuePanel);

        add(mainPanel);

        refreshBookingList();

        addButton.addActionListener(e -> addBooking());
        cancelButton.addActionListener(e -> cancelBooking());
        completeButton.addActionListener(e -> markAsCompleted());
        clearDataButton.addActionListener(e -> clearAllData());

        bookingList.setCellRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JLabel label = new JLabel(value.toString());
            if (value.isCompleted()) {
                label.setForeground(Color.GRAY);
                label.setFont(label.getFont().deriveFont(Font.ITALIC));
            }
            if (isSelected) {
                label.setBackground(list.getSelectionBackground());
                label.setForeground(list.getSelectionForeground());
                label.setOpaque(true);
            }
            return label;
        });
    }

    private void refreshBookingList() {
        bookingListModel.clear();
        for (Customer c : bookingManager.getAllBookings()) {
            bookingListModel.addElement(c);
        }
        updateRevenue();
    }

    private void addBooking() {
        String name = nameField.getText().trim();
        String service = (String) serviceComboBox.getSelectedItem();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the customer name.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (service == null) {
            JOptionPane.showMessageDialog(this, "Please select a service.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double price = services.get(service);
        Customer customer = new Customer(name, service, price, LocalDateTime.now());
        bookingManager.addBooking(customer);
        bookingListModel.addElement(customer);

        nameField.setText("");
        serviceComboBox.setSelectedIndex(0);
        updateRevenue();

        JOptionPane.showMessageDialog(this, "Booking added for " + name + ".");
    }

    private void cancelBooking() {
        Customer selected = bookingList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select a booking to cancel.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (selected.isCompleted()) {
            JOptionPane.showMessageDialog(this, "Completed bookings cannot be canceled.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Cancel booking for " + selected.getName() + "?",
                "Confirm Cancel", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            bookingManager.cancelBooking(selected);
            bookingListModel.removeElement(selected);
            updateRevenue();
            JOptionPane.showMessageDialog(this, "Booking canceled.");
        }
    }

    private void markAsCompleted() {
        Customer selected = bookingList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select a booking to mark as completed.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (selected.isCompleted()) {
            JOptionPane.showMessageDialog(this, "This booking is already marked as completed.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        bookingManager.markAsCompleted(selected);
        bookingList.repaint();
        updateRevenue();

        JOptionPane.showMessageDialog(this, "Booking marked as completed.");
    }

    private void clearAllData() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete all bookings?",
                "Confirm Data Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            bookingManager.clearAllData();
            bookingListModel.clear();
            updateRevenue();
            JOptionPane.showMessageDialog(this, "All booking data has been cleared.");
        }
    }

    private void updateRevenue() {
        LocalDateTime now = LocalDateTime.now();

        double todayTotal = bookingManager.getRevenueForDay(now);
        double monthTotal = bookingManager.getRevenueForMonth(now);
        double yearTotal = bookingManager.getRevenueForYear(now);

        dailyRevenueLabel.setText("Today's Revenue: R" + String.format("%.2f", todayTotal));
        monthlyRevenueLabel.setText("This Month's Revenue: R" + String.format("%.2f", monthTotal));
        yearlyRevenueLabel.setText("This Year's Revenue: R" + String.format("%.2f", yearTotal));
    }
}