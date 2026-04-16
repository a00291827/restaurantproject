package restaurant.gui;
//imports
//classes
import restaurant.data.SampleData;
import restaurant.model.Customer;
import restaurant.model.MenuItem;
import restaurant.model.Order;
//service classes
import restaurant.service.FileService;
import restaurant.service.KitchenService;
import restaurant.service.LocalizationService;
import restaurant.service.MenuService;
import restaurant.service.ReportService;
//for the GUI
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
//for layouts
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

//GUI makes window with menu and orders with service objects
public class RestaurantGUI extends JFrame {

    private final JTextArea outputArea;

    private final List<MenuItem> menu;
    private final List<Order> orders;

    private final MenuService menuService;
    private final ReportService reportService;
    private final KitchenService kitchenService;
    private final FileService fileService;
    private final LocalizationService localizationService;

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
//tracks language
    private Locale currentLocale = Locale.ENGLISH;
    private JComboBox<String> languageDropdown;

    public RestaurantGUI() {
//load menu and orders
        menu = SampleData.menu();
        orders = new ArrayList<>(SampleData.orders(menu));

        menuService = new MenuService(menu);
        reportService = new ReportService();
        kitchenService = new KitchenService();
        fileService = new FileService();
        localizationService = new LocalizationService();
//jframe setup
        setTitle("Restaurant Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Restaurant Management System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
//button panel
        JPanel buttons = new JPanel(new GridLayout(0, 2, 10, 10));

        JButton sorted = new JButton("Sorted Menu");
        JButton cheapest = new JButton("Cheapest Item");
        JButton collectors = new JButton("Collectors Report");
        JButton process = new JButton("Process Orders");
        JButton localisation = new JButton("Show Current Welcome");
        JButton save = new JButton("Save Orders");
        JButton food = new JButton("Food");
        JButton drinks = new JButton("Drinks");
        JButton desserts = new JButton("Desserts");
        JButton expensive = new JButton("Expensive Items");
        JButton create = new JButton("Create Order");
        JButton exit = new JButton("Exit");

        buttons.add(sorted);
        buttons.add(cheapest);
        buttons.add(collectors);
        buttons.add(process);
        buttons.add(localisation);
        buttons.add(save);
        buttons.add(food);
        buttons.add(drinks);
        buttons.add(desserts);
        buttons.add(expensive);
        buttons.add(create);
        buttons.add(exit);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setMargin(new Insets(10, 10, 10, 10));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(title, BorderLayout.NORTH);
//panel for laanguage
        JPanel languagePanel = new JPanel();
        JLabel languageLabel = new JLabel("Language:");
        languageDropdown = new JComboBox<>(new String[]{
                "English",
                "French",
                "Portuguese",
                "Spanish",
                "German"
        });

        languageDropdown.addActionListener(e -> changeLanguage());

        languagePanel.add(languageLabel);
        languagePanel.add(languageDropdown);

        topPanel.add(languagePanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(buttons, BorderLayout.WEST);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        sorted.addActionListener(e -> showSorted());
        cheapest.addActionListener(e -> showCheapest());
        collectors.addActionListener(e -> showCollectors());
        process.addActionListener(e -> processOrders());
        localisation.addActionListener(e -> showLocalisation());
        save.addActionListener(e -> saveOrders());
        food.addActionListener(e -> showCategory("Food"));
        drinks.addActionListener(e -> showCategory("Drink"));
        desserts.addActionListener(e -> showCategory("Dessert"));
        expensive.addActionListener(e -> showExpensive());
        create.addActionListener(e -> createOrder());
        exit.addActionListener(e -> System.exit(0));

        showWelcomeScreen();
    }
//displays translated message
    private void changeLanguage() {
        String selected = (String) languageDropdown.getSelectedItem();

        if (selected == null) {
            currentLocale = Locale.ENGLISH;
        } else {
            switch (selected) {
                case "French" -> currentLocale = Locale.FRANCE;
                case "Portuguese" -> currentLocale = new Locale("pt", "PT");
                case "Spanish" -> currentLocale = new Locale("es", "ES");
                case "German" -> currentLocale = new Locale("de", "DE");
                default -> currentLocale = Locale.ENGLISH;
            }
        }

        ResourceBundle bundle = localizationService.bundle(currentLocale);
        outputArea.setText(
                "Language changed to: " + selected + "\n\n" +
                bundle.getString("welcome")
        );
    }

    private void showWelcomeScreen() {
        ResourceBundle bundle = localizationService.bundle(currentLocale);
        outputArea.setText(
                bundle.getString("welcome") + "\n\n" +
                "Select an option from the menu."
        );
    }
//sorted by price
    private void showSorted() {
        StringBuilder sb = new StringBuilder("Sorted Menu\n\n");
        menuService.sortedByPrice()
                .forEach(i -> sb.append(format(i)).append("\n"));
        outputArea.setText(sb.toString());
    }

    private void showCheapest() {
        StringBuilder sb = new StringBuilder("Cheapest Item\n\n");
        menuService.cheapest()
                .ifPresent(i -> sb.append(format(i)));
        outputArea.setText(sb.toString());
    }

    private void showCategory(String category) {
        StringBuilder sb = new StringBuilder(category + "\n\n");
        menuService.byCategory(category)
                .forEach(i -> sb.append(format(i)).append("\n"));
        outputArea.setText(sb.toString());
    }

    private void showExpensive() {
        StringBuilder sb = new StringBuilder("Items over €10.00\n\n");
        menuService.filter(i -> i.price() > 10)
                .forEach(i -> sb.append(format(i)).append("\n"));
        outputArea.setText(sb.toString());
    }

    private void showCollectors() {
        StringBuilder sb = new StringBuilder("Collectors\n\n");
        sb.append("toMap:\n").append(reportService.toMap(menu)).append("\n\n");
        sb.append("group:\n").append(reportService.group(menu)).append("\n\n");
        sb.append("partition:\n").append(reportService.partition(menu));
        outputArea.setText(sb.toString());
    }
//sends order to kitchenservice
    private void processOrders() {
        StringBuilder sb = new StringBuilder("Processing Orders\n\n");
        sb.append("Time: ").append(LocalDateTime.now().format(formatter)).append("\n\n");

        kitchenService.process(orders)
                .forEach(r -> sb.append(r).append("\n"));

        sb.append("\nOrders:\n");
        for (Order o : orders) {
            sb.append(o.getOrderId())
              .append(" | ")
              .append(o.getCustomer().name())
              .append(" | ")
              .append(o.getStatus())
              .append(" | €")
              .append(String.format("%.2f", o.total()))
              .append("\n");
        }

        outputArea.setText(sb.toString());
    }

    private void showLocalisation() {
        ResourceBundle bundle = localizationService.bundle(currentLocale);
        outputArea.setText(
                "Current language: " + languageDropdown.getSelectedItem() + "\n\n" +
                bundle.getString("welcome")
        );
    }

    private void saveOrders() {
        try {
            fileService.save(orders);
            outputArea.setText("Orders saved at " +
                    LocalDateTime.now().format(formatter));
        } catch (Exception e) {
            outputArea.setText("Error saving orders");
        }
    }

    private void createOrder() {

        String name = JOptionPane.showInputDialog(this, "Customer name:");
        if (name == null || name.isBlank()) return;

        String email = JOptionPane.showInputDialog(this, "Customer email:");
        if (email == null || email.isBlank()) return;

        Customer customer = new Customer("C" + (orders.size() + 1), name, email);
        Order order = new Order("O" + (orders.size() + 1), customer);

        MenuItem foodItem = chooseItem("Food");
        if (foodItem != null) {
            int qty = getQuantity();
            if (qty > 0) {
                order.addItem(foodItem, qty);
            }
        }

        MenuItem drinkItem = chooseItem("Drink");
        if (drinkItem != null) {
            int qty = getQuantity();
            if (qty > 0) {
                order.addItem(drinkItem, qty);
            }
        }

        MenuItem dessertItem = chooseItem("Dessert");
        if (dessertItem != null) {
            int qty = getQuantity();
            if (qty > 0) {
                order.addItem(dessertItem, qty);
            }
        }

        if (order.getItems().isEmpty()) {
            outputArea.setText("No items were selected. Order was not created.");
            return;
        }

        orders.add(order);

        StringBuilder sb = new StringBuilder();
        sb.append("Order Created\n\n");
        sb.append("Customer: ").append(customer.name()).append("\n");
        sb.append("Email: ").append(customer.email()).append("\n");
        sb.append("Order ID: ").append(order.getOrderId()).append("\n\n");
        sb.append("Items:\n");

        order.getItems().forEach(i ->
                sb.append(i.getItem().name())
                  .append(" x")
                  .append(i.getQuantity())
                  .append(" - €")
                  .append(String.format("%.2f", i.lineTotal()))
                  .append("\n")
        );

        sb.append("\nTotal: €")
          .append(String.format("%.2f", order.total()));

        outputArea.setText(sb.toString());
    }
//displays list of available items
    private MenuItem chooseItem(String category) {

        List<MenuItem> items = menuService.byCategory(category);

        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No " + category + " items available.");
            return null;
        }

        String[] options = items.stream()
                .map(this::format)
                .toArray(String[]::new);

        int choice = JOptionPane.showOptionDialog(
                this,
                "Choose a " + category,
                category,
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice >= 0) {
            return items.get(choice);
        }

        return null;
    }
//ask for quantity
    private int getQuantity() {
        try {
            String input = JOptionPane.showInputDialog(this, "Enter quantity:");
            if (input == null || input.isBlank()) {
                return 0;
            }
            return Integer.parseInt(input);
        } catch (Exception e) {
            return 0;
        }
    }

    private String format(MenuItem i) {
        return i.name() + " (" + i.category() + ") - €" +
                String.format("%.2f", i.price());
    }
//entry point for gui
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RestaurantGUI().setVisible(true));
    }
}