import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    // Declare radio buttons
    JRadioButton bird, cat, dog, rabbit, pig;
    JButton showButton;

    public RadioButtonDemo() {
        setTitle("RadioButtonDemo");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Create radio buttons
        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        // Group them so only one can be selected
        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        // Create button to display selection
        showButton = new JButton("Show Selection");

        // Add action listener
        showButton.addActionListener(this);

        // Add components to frame
        add(bird);
        add(cat);
        add(dog);
        add(rabbit);
        add(pig);
        add(showButton);
    }

    @Override
public void actionPerformed(ActionEvent e) {

    String selectedPet = "";
    String imagePath = "";

    if (bird.isSelected()) {
        selectedPet = "Bird";
        imagePath = "images/bird.jpeg";
    }
    else if (cat.isSelected()) {
        selectedPet = "Cat";
        imagePath = "images/cat.jpeg";
    }
    else if (dog.isSelected()) {
        selectedPet = "Dog";
        imagePath = "images/dog.jpeg";
    }
    else if (rabbit.isSelected()) {
        selectedPet = "Rabbit";
        imagePath = "images/rabbit.jpeg";
    }
    else if (pig.isSelected()) {
        selectedPet = "Pig";
        imagePath = "images/pig.jpeg";
    }
    else {
        JOptionPane.showMessageDialog(this, "No pet selected");
        return;
    }
// Load original image
ImageIcon icon = new ImageIcon(imagePath);

// Resize image to 150x150
Image img = icon.getImage();
Image resizedImg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
ImageIcon resizedIcon = new ImageIcon(resizedImg);

// Show message dialog with resized image
JOptionPane.showMessageDialog(
        this,
        "You selected: " + selectedPet,
        "Pet Selection",
        JOptionPane.INFORMATION_MESSAGE,
        resizedIcon
);
}
    public static void main(String[] args) {
        new RadioButtonDemo().setVisible(true);
    }
}