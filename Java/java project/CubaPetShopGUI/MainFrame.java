import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private PetManager manager = new PetManager(10);

    private JTextField nameField = new JTextField(10);
    private JTextField ageField = new JTextField(5);
    private JTextField extraField = new JTextField(10);
    private JComboBox typeBox = new JComboBox(); // Ignoring <String> to avoid warning
    private JTextArea displayArea = new JTextArea(12, 40);

    public MainFrame() {
        setTitle("Cuba Pet Shop Management System");
        setSize(650, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        Color deepGreen = new Color(0, 77, 64);
        Color softYellow = new Color(255, 249, 196);
        Color white = Color.WHITE;

        getContentPane().setBackground(softYellow);
        Font labelFont = new Font("SansSerif", Font.BOLD, 13);

        typeBox.addItem("Dog");
        typeBox.addItem("Cat");

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBackground(deepGreen);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(white, 2), "Enter Pet Info", 0, 0, labelFont, white));

        JLabel nameLabel = new JLabel("Name:");
        JLabel ageLabel = new JLabel("Age:");
        JLabel typeLabel = new JLabel("Type:");
        JLabel extraLabel = new JLabel("Breed/Color:");

        JLabel[] labels = {nameLabel, ageLabel, typeLabel, extraLabel};
        for (int i = 0; i < labels.length; i++) {
            labels[i].setFont(labelFont);
            labels[i].setForeground(softYellow);
        }

        formPanel.add(nameLabel); formPanel.add(nameField);
        formPanel.add(ageLabel); formPanel.add(ageField);
        formPanel.add(typeLabel); formPanel.add(typeBox);
        formPanel.add(extraLabel); formPanel.add(extraField);

        JButton addBtn = new JButton("Add Pet");
        JButton deleteBtn = new JButton("Delete Pet");
        JButton showBtn = new JButton("Show Pets");

        JButton[] buttons = {addBtn, deleteBtn, showBtn};
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setBackground(softYellow);
            buttons[i].setForeground(deepGreen);
            buttons[i].setFocusPainted(false);
        }

        formPanel.add(addBtn); formPanel.add(deleteBtn);

        displayArea.setFont(new Font("Verdana", Font.BOLD, 13));
        displayArea.setEditable(false);
        displayArea.setBackground(deepGreen);
        displayArea.setForeground(white);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(deepGreen), "Pet List", 0, 0, labelFont, deepGreen));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(softYellow);
        bottomPanel.add(showBtn);

        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addPet());
        showBtn.addActionListener(e -> showPets());
        deleteBtn.addActionListener(e -> deletePet());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addPet() {
        try {
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String type = (String) typeBox.getSelectedItem();
            String extra = extraField.getText();

            Pet pet = null;
            if ("Dog".equals(type)) {
                pet = new Dog(name, age, extra);
            } else if ("Cat".equals(type)) {
                pet = new Cat(name, age, extra);
            }

            if (manager.addPet(pet)) {
                displayArea.setText("Pet added successfully\n");
            } else {
                displayArea.setText("Pet list is full!\n");
            }
        } catch (Exception ex) {
            displayArea.setText("Error: Invalid input\n");
        }
    }

    private void showPets() {
        Pet[] pets = manager.getPets();
        StringBuilder sb = new StringBuilder("All Pets:\n");
        for (int i = 0; i < pets.length; i++) {
            if (pets[i] != null) {
                sb.append((i + 1)).append(". ")
                  .append(pets[i].getName()).append(", ")
                  .append(pets[i].getAge()).append(" yrs, ")
                  .append(pets[i].getType()).append(", ")
                  .append(pets[i].getExtraInfo()).append("\n");
            }
        }
        displayArea.setText(sb.toString());
    }

    private void deletePet() {
        String name = nameField.getText();
        if (manager.deletePet(name)) {
            displayArea.setText("Pet deleted");
        } else {
            displayArea.setText("Pet not found");
        }
    }
}
