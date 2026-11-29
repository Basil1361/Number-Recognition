import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

// I want the UI to follow the image given. 

class UI extends JPanel{
    
    public UI(){
        // Layout Reference (creating transparent boxes)
        // https://docs.oracle.com/javase/tutorial/uiswing/layout/box.html

        JPanel pane = new JPanel();
        pane.setLayout(new BoxLayout(pane, BoxLayout.Y_AXIS));
        // Title -----------
        JLabel title = new JLabel("<html><h1><b>Draw one digit (0–9)</b></h1></html>");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setHorizontalAlignment(JLabel.CENTER);
        pane.add(title);
        pane.add(Box.createRigidArea(new Dimension(0, 10)));

        // Drawing + Canvas -----------
        Drawing drawing = new Drawing();
        pane.add(Box.createRigidArea(new Dimension(0, 5)));

        // Prediction Label + Button -----------
        Message message = new Message();
        pane.add(new Buttons(message, drawing));
        pane.add(drawing);
        pane.add(Box.createRigidArea(new Dimension(0,5)));
        pane.add(message);

        // Remember, this add(pane) means the UI adds pane in!
        add(pane);
    }
}

// Doing doodles that exist in the designated box area. Cannot be drawn outside of box.
// Reference: https://docs.oracle.com/javase/tutorial/uiswing/painting/step2.html
class Drawing extends JPanel{
    // Mouse Hover Points -----------
    // Coordinates is when I start to click
    ArrayList<Point> coordinates = new ArrayList<Point>();
    // This is when I start from the point of clicking to drag until stop.
    ArrayList<Point> strokes = new ArrayList<Point>();
    // This is origin point, when I start to plot.
    Point origin;

    public void clearDrawing() {
        coordinates.clear();
        strokes.clear();
        repaint();
    }

    Drawing(){
    class Draw extends JPanel{
        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setStroke(new BasicStroke(4.0f)); // 4px wide solid line
            for (int i = 1; i < strokes.size(); i+=2){
                Point prev = strokes.get(i-1);
                Point current = strokes.get(i);
                g2.drawLine(prev.x, prev.y, current.x, current.y);
            }
        }
    }
        JPanel drawingBox = new Draw();
        drawingBox.setBackground(Color.LIGHT_GRAY);
        Dimension size = new Dimension(250, 200);
        drawingBox.setPreferredSize(size);
        drawingBox.setMinimumSize(size);
        drawingBox.setMaximumSize(size);
        drawingBox.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        drawingBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(drawingBox);
        
        // when I draw, it covers two things:
        // when I press, it starts to draw, 
        // when I drag, it continues to draw.
        class Sketch extends MouseAdapter{
            @Override
            public void mousePressed(MouseEvent e){
                origin = e.getPoint();
                drawingBox.repaint();
            }
            @Override
            public void mouseDragged(MouseEvent e){
                strokes.add(origin);
                strokes.add(e.getPoint());
                origin = e.getPoint();
                drawingBox.repaint();
            }
        }

        Sketch sketch = new Sketch();
        drawingBox.addMouseListener(sketch);
        drawingBox.addMouseMotionListener(sketch);

    }
}

// creating two buttons
// .x and .y outputs integers.
class Buttons extends JPanel{
    Buttons(Message message, Drawing drawing){
        JButton predict = new JButton("Predict");
        predict.addActionListener(e -> {
            if (drawing.strokes.isEmpty()){
                message.setPrediction("Draw a digit first!");
                return;
            }
            try(PrintWriter pw = new PrintWriter(new FileOutputStream("numbers.csv"))){
                pw.println("x,y");
                for (Point point : drawing.strokes){
                    pw.print(point.x);
                    pw.print(",");
                    pw.print(point.y);
                    pw.println();
                }
                if (drawing.strokes.isEmpty()){
                    message.setPrediction("Draw a digit first");
                }
                else{
                    message.setPrediction("CSV Loaded for Prediction");
                }
            }
            catch(FileNotFoundException ex){
                System.err.println("Could not open or create the file: " + ex.getMessage());
            }
        });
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
        
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);
        box.add(label, BorderLayout.CENTER);
        add(box);
    }

    public void setPrediction(String text) {
        label.setText(text);
    }
}

