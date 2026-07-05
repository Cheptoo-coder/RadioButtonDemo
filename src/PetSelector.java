import javax.swing.*;
import java.awt.*;

public class PetSelector extends JFrame {

    private JLabel imageLabel;

    public PetSelector() {

        setTitle("Pet Selector");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Left panel for radio buttons
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5, 1));

        JRadioButton bird = new JRadioButton("Bird");
        JRadioButton cat = new JRadioButton("Cat");
        JRadioButton dog = new JRadioButton("Dog");
        JRadioButton rabbit = new JRadioButton("Rabbit");
        JRadioButton pig = new JRadioButton("Pig");

        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        leftPanel.add(bird);
        leftPanel.add(cat);
        leftPanel.add(dog);
        leftPanel.add(rabbit);
        leftPanel.add(pig);

        // Image label
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        add(leftPanel, BorderLayout.WEST);
        add(imageLabel, BorderLayout.CENTER);

        // Radio button actions
        bird.addActionListener(e -> showPet("Bird", "images/bird.jpg.jpeg"));
        cat.addActionListener(e -> showPet("Cat", "images/cat.jpg.jpeg"));
        dog.addActionListener(e -> showPet("Dog", "images/dog.jpg.jpeg"));
        rabbit.addActionListener(e -> showPet("Rabbit", "images/rabbit.jpg.jpeg"));
        pig.addActionListener(e -> showPet("Pig", "images/pig.jpg.jpeg"));

        setVisible(true);
    }

    private void showPet(String pet, String image) {

        ImageIcon icon = new ImageIcon(image);
        Image img = icon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(img));

        JOptionPane.showMessageDialog(this,
                "You selected: " + pet);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PetSelector());
    }
}
