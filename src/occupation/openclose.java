package occupation;
import java.util.ArrayList;
import javax.swing.*;

public class openclose extends Thread {
    ArrayList<JLabel> labels;
    ArrayList<Border> borders;

    public openclose(ArrayList<JLabel> labels, ArrayList<Border> borders) {
        this.labels = labels;
        this.borders = borders;
    }

    public void run() {
        while (true) {
            try {
                Thread.sleep(2000);
                for (int i = 0; i < borders.size(); i++) {
                    Border b = borders.get(i);
                    b.isClosed = !b.isClosed;
                    JLabel label = labels.get(i);
                    label.setText(b.displayStatusongUI());
                }
            } catch (InterruptedException interruptedException) {
                System.err.println(interruptedException.toString());
            }
        }
    }
}
