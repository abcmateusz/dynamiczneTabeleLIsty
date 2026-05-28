import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private JTextField taskField;
    private JLabel counterLabel;

    public Main() {

        setTitle("Menedżer Zadań");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new BorderLayout());

        taskField = new JTextField();

        JButton addButton = new JButton("dodaj");

        topPanel.add(taskField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);

        JScrollPane scrollPane = new JScrollPane(taskList);

        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        JButton removeButton = new JButton("usun");

        counterLabel = new JLabel("zadan: 0");

        bottomPanel.add(counterLabel, BorderLayout.WEST);
        bottomPanel.add(removeButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addTask());

        taskField.addActionListener(e -> addTask());

        removeButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();

            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
                updateCounter();
            }
        });

        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2) {

                    int index = taskList.locationToIndex(e.getPoint());

                    if (index != -1) {
                        listModel.remove(index);
                        updateCounter();
                    }
                }
            }
        });
    }

    private void addTask() {

        String task = taskField.getText().trim();

        if (task.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "nie  może być puste",
                    "Błąd",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        listModel.addElement(task);

        taskField.setText("");

        updateCounter();
    }

    private void updateCounter() {
        counterLabel.setText("Zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}