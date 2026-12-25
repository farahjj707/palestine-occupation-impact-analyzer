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
                SwingUtilities.invokeLater(() -> {
                    for (int i = 0; i < Math.min(borders.size(), labels.size()); i++) {
                        Border b = borders.get(i);
                        b.isClosed = !b.isClosed;
                        labels.get(i).setText(b.displayStatusongUI());
                    }
                });
            } catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
