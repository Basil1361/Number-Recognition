import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

// I want the UI to follow the image given. 

class UI extends JPanel{
    
    public UI(){
        // Reference:
        // https://docs.oracle.com/javase/tutorial/uiswing/layout/box.html?
        JPanel pane = new JPanel();
        pane.setLayout(new BoxLayout(pane, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("<html><h1><b>Draw one digit (0–9)</b></h1></html>");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setHorizontalAlignment(JLabel.CENTER);
        // after everything is completed.
        pane.add(title);
        add(pane);
        // adding an invisible box for spacing.
        pane.add(Box.createRigidArea(new Dimension(0, 10)));

        pane.add(new Drawing());
        pane.add(Box.createRigidArea(new Dimension(0, 5)));
        pane.add(new Buttons());
        pane.add(Box.createRigidArea(new Dimension(0, 5)));
        pane.add(new Message());

        


    }
}
// adding drawing here.
// since the website's one surrounds the entire window, we create a new panel that determines it's size.
// we can actually use this. instead.
class Drawing extends JPanel{
    Drawing(){
        JPanel drawingBox = new JPanel();
        drawingBox.setBackground(Color.LIGHT_GRAY);
        Dimension size = new Dimension(250, 200);
        drawingBox.setPreferredSize(size);
        drawingBox.setMinimumSize(size);
        drawingBox.setMaximumSize(size);
        drawingBox.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        drawingBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(drawingBox);
    }
}

// creating two buttons
class Buttons extends JPanel{
    Buttons(){
        JButton predict = new JButton("Predict");
        JButton clear = new JButton("Clear");

        predict.setBackground(new Color(0, 136, 255));
        predict.setPreferredSize(new Dimension(100,30));
        clear.setPreferredSize(new Dimension(100,30));
        var spacing = Box.createRigidArea(new Dimension(20, 0));
        add(predict);
        add(spacing);
        add(clear);
    }
}

class Message extends JPanel{
    Message(){
        JPanel box = new JPanel(new BorderLayout());
        box.setPreferredSize(new Dimension(300, 100));
        box.setAlignmentX(Component.CENTER_ALIGNMENT);
        box.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        // -----------------------
        JLabel label = new JLabel("Prediction: ");
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);
        // -----------------------
        box.add(label, BorderLayout.CENTER);
        add(box);
    }
}
