import javax.swing.JFrame;

class Background{
    void main(){
        JFrame frame = new JFrame("Digit Prediction");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(720, 480);
        frame.add(new UI());
        frame.setVisible(true);

    }
}