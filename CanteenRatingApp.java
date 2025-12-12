import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CanteenRatingApp extends JFrame {

    private JComboBox<String> foodItemBox;
    private JSlider ratingSlider;
    private JTextArea feedbackArea;
    private DefaultListModel<String> ratingListModel;

    public CanteenRatingApp() {
        setTitle("Canteen Food Rating App");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------- TOP PANEL ----------
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(3, 2, 10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel foodLabel = new JLabel("Select Food Item:");
        foodItemBox = new JComboBox<>(new String[] {
                "Fried Rice", "Chicken Curry", "Noodles",
                "Veg Thali", "Samosa", "Tea", "Coffee", "Juice"
        });

        JLabel ratingLabel = new JLabel("Rate (1 to 5):");
        ratingSlider = new JSlider(1, 5, 3);
        ratingSlider.setMajorTickSpacing(1);
        ratingSlider.setPaintTicks(true);
        ratingSlider.setPaintLabels(true);

        JLabel feedbackLabel = new JLabel("Feedback:");
        feedbackArea = new JTextArea(3, 20);
        feedbackArea.setLineWrap(true);
        feedbackArea.setWrapStyleWord(true);

        topPanel.add(foodLabel);
        topPanel.add(foodItemBox);
        topPanel.add(ratingLabel);
        topPanel.add(ratingSlider);
        topPanel.add(feedbackLabel);
        topPanel.add(new JScrollPane(feedbackArea));

        add(topPanel, BorderLayout.NORTH);

        // ---------- CENTER LIST ----------
        ratingListModel = new DefaultListModel<>();
        JList<String> ratingList = new JList<>(ratingListModel);
        add(new JScrollPane(ratingList), BorderLayout.CENTER);

        // ---------- BOTTOM PANEL ----------
        JButton submitButton = new JButton("Submit Rating");
        JButton clearButton = new JButton("Clear");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(submitButton);
        bottomPanel.add(clearButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // ---------- EVENT HANDLERS ----------
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String food = (String) foodItemBox.getSelectedItem();
                int rating = ratingSlider.getValue();
                String feedback = feedbackArea.getText().trim();

                String entry = "Food: " + food +
                               " | Rating: " + rating +
                               " | Feedback: " + (feedback.isEmpty() ? "None" : feedback);

                ratingListModel.addElement(entry);
                feedbackArea.setText("");
                JOptionPane.showMessageDialog(null, "Rating submitted!");
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ratingListModel.clear();
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CanteenRatingApp().setVisible(true);
        });
    }
}
