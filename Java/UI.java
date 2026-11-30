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

class UI extends JPanel{

    
    public UI(){
        JPanel pane = new JPanel();
        pane.setLayout(new BoxLayout(pane, BoxLayout.Y_AXIS));
        // Title -----------
        JLabel title = new JLabel("<html><h1><b>Draw one digit (0–9)</b></h1></html>");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setHorizontalAlignment(JLabel.CENTER);
        pane.add(title);

        // Adding an empty box to leave vertical space.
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

        // add(pane) means the UI adds pane in!
        add(pane);
    }
}


class Drawing extends JPanel{
    // Mouse Hover Points -----------

    /*
    Thinking process:
    I want my mouse to record my drag positions.
    Strokes store that drag, and I store the coordinates later in a CSV file to be able to be access later through model.ipynb.
    The coordinates array is to prevent the joining of lines when I release my mouse and
    start a new line. 
    */
    
    ArrayList<Point> coordinates = new ArrayList<Point>();
    ArrayList<Point> strokes = new ArrayList<Point>();
    // This is origin point, when I start to plot.
    Point origin;

    // this is part of the clear button program.
    public void clearDrawing() {
        coordinates.clear();
        strokes.clear();
        repaint();
    }

    /*
    Thinking Process: 
    Why i += 2? 
    Let's say 
    Point A = index 0 (with coordinate x1, y1)
    Point B = index 1 (with coordinate x2, y2)
    Point C = index 2 (with coordinate x3, y3)

    Now the Idea is: We Want a line between A -> B, and B -> C ....
    So: 
    When i = 1, 
    prev = strokes.get(0) = A
    current = strokes.get(1) = B
    Line A -> B is drawn.

    When i = 2,
    prev = strokes.get(1) = B
    current = strokes.get(2) = C
    Line B -> C is drawn
    */
    Drawing(){
    class Draw extends JPanel{
        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setStroke(new BasicStroke(4.0f));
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
        /*
        MouseListener detects when I press the button to start drawing, 
        MouseMotionListener tracks where I drag the mouse to start drawing.
         */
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
                    // getX() and getY() outputs floats.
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

