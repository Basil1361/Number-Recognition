import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Path2D;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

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
        Drawing drawing = new Drawing();
        pane.add(drawing);
        pane.add(Box.createRigidArea(new Dimension(0, 5)));
        Message message = new Message();
        pane.add(new Buttons(message, drawing));
        pane.add(Box.createRigidArea(new Dimension(0, 5)));
        pane.add(message);
}
}
// adding drawing here.
// since the website's one surrounds the entire window, we create a new panel that determines it's size.
// we can actually use this. instead.
class Drawing extends JPanel {
    private final DrawingBox drawingBox = new DrawingBox();
    Drawing() {
        drawingBox.setBackground(Color.LIGHT_GRAY);

        Dimension size = new Dimension(250, 200);
        drawingBox.setPreferredSize(size);
        drawingBox.setMinimumSize(size);
        drawingBox.setMaximumSize(size);

        drawingBox.setBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2)
        );
        drawingBox.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(drawingBox);
    }
    
    void clearDrawing() {
        drawingBox.clearDrawing();
    }
}

class DrawingBox extends JPanel {
    private final Path2D.Double strokes = new Path2D.Double();


    void clearDrawing() {
        strokes.reset();
        repaint();
}
    DrawingBox() {
        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // Start a new stroke at the mouse position.
                strokes.moveTo(e.getX(), e.getY());

                // Allow a single click to make a dot.
                strokes.lineTo(e.getX(), e.getY());
                repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                // Extend the stroke to the new mouse position.
                strokes.lineTo(e.getX(), e.getY());
                repaint();
            }
        };

        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D pen = (Graphics2D) g.create();

        pen.setColor(Color.BLACK);
        pen.setStroke(new BasicStroke(
            8,
            BasicStroke.CAP_ROUND,
            BasicStroke.JOIN_ROUND
        ));

        pen.draw(strokes);
        pen.dispose();
    }
}

// creating two buttons
class Buttons extends JPanel{
    Buttons(Message message, Drawing drawing){
        JButton predict = new JButton("Predict");
        JButton clear = new JButton("Clear");
        clear.addActionListener(e -> {
            drawing.clearDrawing();
            message.setPrediction("Done Reset");
        });        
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
    private final JLabel label = new JLabel("Prediction: ");
    Message(){
        JPanel box = new JPanel(new BorderLayout());
        box.setPreferredSize(new Dimension(300, 100));
        box.setAlignmentX(Component.CENTER_ALIGNMENT);
        box.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        // -----------------------
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);
        // -----------------------
        box.add(label, BorderLayout.CENTER);
        add(box);
    }

    public void setPrediction(String text) {
        label.setText(text);
    }
}
