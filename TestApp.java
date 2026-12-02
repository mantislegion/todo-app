import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
 
public class TestApp extends JFrame { // Main class, the entry point of the program
   
    private final JPanel listPanel;
    private final JTextField inputField; // Text field for user input
    private final Path saveFile = Paths.get(
            System.getProperty("user.home"), ".todo-list.txt");
    private final List<String> items = new ArrayList<>();


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestApp().setVisible(true));
    }

    public TestApp() {
        super("Main Window"); // Call the superclass constructor to set the title of the window
        setTitle("To-Do List");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout(10, 10)); // Set layout manager for the main window with horizontal and vertical gaps of 10 pixels
        listPanel = new JPanel(); // Create a new JPanel to hold the list of items
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS)); // Set the layout of the list panel to a vertical BoxLayout
        inputField = new JTextField(20); // Create a new JTextField for user input with a width of 20 columns

        JButton addButton = new JButton("Add"); // Create a new JButton for adding items
        addButton.addActionListener(event -> addItem()); // Add an action listener to the button that calls the addItem() method when clicked
        inputField.addActionListener(event -> addItem()); // Add an action listener to the input field that calls the addItem() method when the Enter key is pressed

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5)); // Create a new JPanel to hold the input field and add button with a BorderLayout and horizontal and vertical gaps of 5 pixels
        inputPanel.add(inputField, BorderLayout.CENTER); // Add the input field to the center of the input panel
        inputPanel.add(addButton, BorderLayout.EAST); // Add the add button to the right/east of the input panel

        add(new JScrollPane(listPanel), BorderLayout.CENTER); // Add the list panel to the center of the main window wrapped in a JScrollPane to allow scrolling
        add(inputPanel, BorderLayout.SOUTH); // Add the input panel to the bottom/south of the main window
        loadItems();
    }

    private void addItem() {
        String item = inputField.getText().trim(); //get input
        if (!item.isEmpty()) { // Check if the input is not empty
            items.add(item);
            addItemRow(item);
            saveItems();
            inputField.setText(""); //clear input field after item added
        }

        inputField.requestFocusInWindow(); //set focus back to input field after item added
    }

    private void addItemRow(String item) {
        JPanel itemRow = new JPanel(new BorderLayout(5, 5)); // make new row for item
        itemRow.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6)); // padding
        itemRow.add(new JLabel(item), BorderLayout.CENTER); //item label input here

        JButton removeButton = new JButton("Remove"); //create remove button
        removeButton.addActionListener(event -> {
            items.remove(item);
            listPanel.remove(itemRow);
            listPanel.revalidate();
            listPanel.repaint();
            saveItems();
        });
        itemRow.add(removeButton, BorderLayout.EAST); // add remove button to right/east of each item row
        itemRow.setPreferredSize(new Dimension(itemRow.getPreferredSize().width, 40)); // set preferred size of item row to a height of 40 pixels
        itemRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));  // set maximum size of item row to a height of 40 pixels and width to maximum value
        itemRow.setAlignmentX(Component.LEFT_ALIGNMENT); // align item row to left
        listPanel.add(itemRow); // add row to list panel
        listPanel.revalidate();
        listPanel.repaint();
    }

    private void loadItems() {
        // Check if the save file exists before attempting to read from it
        if (!Files.exists(saveFile)) {
            return;
        }

        try {
            items.addAll(Files.readAllLines(saveFile, StandardCharsets.UTF_8));
            for (String item : items) {
                addItemRow(item);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Couldn't load your to-do list: " + ex.getMessage(),
                    "Load error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveItems() {
        try {
            Files.write(saveFile, items, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Couldn't save your to-do list: " + ex.getMessage(),
                    "Save error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}

//add line wrapping for long todos
//add ability to edit todos
//add ability to reorder todos
//add ability to mark todos as completed
//add ability to filter todos by completed or not completed
//add ability to clear all completed todos
//add ability to clear all todos
