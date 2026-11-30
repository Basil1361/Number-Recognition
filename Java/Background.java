import javax.swing.JFrame;
import javax.swing.SwingUtilities;

class Background{

    // Basic, Ran on invokeLater so event is ran on EDT.
    void main(){
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Digit Prediction");
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setSize(720, 480);
            frame.add(new UI());
            frame.setVisible(true);
        });
    }
}