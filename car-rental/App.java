import javax.swing.*;
import java.awt.*;

public class App {
    private final Vehicle car = new Vehicle(15000);
    private final RentalService service = new RentalService();

    private final JLabel status = new JLabel();
    private final JCheckBox inspection = new JCheckBox("Техникалық тексеруден өтті", true);
    private final JCheckBox insurance = new JCheckBox("Сақтандыру бар", true);
    private final JTextField mileage = new JTextField("15300");
    private final JTextField distance = new JTextField("300");
    private final JComboBox<FuelType> fuel = new JComboBox<>(FuelType.values());
    private final JLabel cost = new JLabel(" ");
    private final JFrame frame = new JFrame("Көлік жалдау — автопарк");

    private void show() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JButton rent = new JButton("Жалға алу");
        JButton giveBack = new JButton("Қайтару");
        JButton count = new JButton("Жанармай құнын есептеу");

        inspection.addActionListener(e -> {
            car.inspectionPassed = inspection.isSelected();
            update();
        });
        insurance.addActionListener(e -> {
            car.insured = insurance.isSelected();
            update();
        });
        rent.addActionListener(e -> {
            try {
                service.rent(car);
                update();
            } catch (IllegalStateException ex) {
                error("Көлікті жалға беру мүмкін емес");
            }
        });
        giveBack.addActionListener(e -> {
            try {
                service.giveBack(car, Long.parseLong(mileage.getText().trim()));
                update();
            } catch (NumberFormatException ex) {
                error("Жүрісті санмен жазыңыз");
            } catch (IllegalStateException ex) {
                error("Көлік жалға берілмеген");
            } catch (IllegalArgumentException ex) {
                error("Жүріс азаймауы керек");
            }
        });
        count.addActionListener(e -> {
            try {
                int km = Integer.parseInt(distance.getText().trim());
                if (km <= 0 || km > 1_000_000) {
                    error("Қашықтық 1 мен 1000000 км аралығында болуы керек");
                    return;
                }
                cost.setText("Құны: " + FuelCalculator.cost((FuelType) fuel.getSelectedItem(), km) + " тг");
            } catch (NumberFormatException ex) {
                error("Қашықтықты санмен жазыңыз");
            }
        });

        for (Component c : new Component[] {
                status, inspection, insurance, rent,
                new JLabel("Қайтарғандағы жүріс (км):"), mileage, giveBack,
                new JLabel("Жанармай түрі:"), fuel,
                new JLabel("Қашықтық (км):"), distance, count, cost }) {
            panel.add(c);
        }

        update();
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(420, frame.getHeight());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void update() {
        String state;
        if (!car.available) {
            state = "жалға берілген";
        } else if (car.isRentable()) {
            state = "бос";
        } else {
            state = "жалға беруге болмайды";
        }
        status.setText("Жүріс: " + car.getMileage() + " км. Күйі: " + state);
    }

    private void error(String text) {
        JOptionPane.showMessageDialog(frame, text, "Қате", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().show());
    }
}
