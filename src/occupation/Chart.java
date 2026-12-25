package occupation;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Chart extends JPanel {
    private ArrayList<RegionData> regions;

    public Chart(ArrayList<RegionData> regions) {
        this.regions = new ArrayList<>();

        for (RegionData current : regions) {
            boolean found = false;

            for (RegionData unique : this.regions) {
                String uniquen = unique.region;
                String currentn = current.region;

                String uniqueDate = unique.data;
                String currentDate = current.data;

                boolean equalregion = (uniquen == null && currentn == null) ||
                        (uniquen != null && uniquen.equals(currentn));

                boolean equaldate = (uniqueDate == null && currentDate == null) ||
                        (uniqueDate != null && uniqueDate.equals(currentDate));

                if (equalregion && equaldate) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                this.regions.add(current);
            }
        }
    }

    
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();
        int edge = 50;
        if (regions.isEmpty()) return;

        int linewidth = (width - 2 * edge) / regions.size();
        
        int max = 0;
        for (RegionData r : regions) {
            int martyrs = r.warstates.martyrs;
            if (martyrs > max) max = martyrs;
        
        max= Math.max(max, 1);}

        g.drawLine(edge, height - edge, width - edge, height - edge); 
        g.drawLine(edge, edge, edge, height - edge); 

        int  c = 5;
        for (int i = 0; i <= c; i++) {
            int value = (max * i) / c;
            int y = height - edge - (int) (((double) value / max) * (height - 2 * edge));

            g.drawLine(edge - 5, y, edge, y);
            g.drawString(String.valueOf(value), edge - 35, y + 5);
        }

        for (int i = 0; i < regions.size(); i++) {
            RegionData r = regions.get(i);
            int martyrs = r.warstates.martyrs;

            int tall = (int) (((double) martyrs / max) * (height - 2 * edge));
            int x = edge + i * linewidth + 10;
            int y = height - edge - tall;

            g.setColor(Color.RED);
            g.fillRect(x, y, linewidth - 20, tall);
            g.setColor(Color.BLACK);
            g.drawRect(x, y, linewidth - 20, tall);

            String label1 = r.region;
            String label2 = r.data;
            int label3 = x;
            int label4 = height - edge + 15;

            g.drawString(label1, label3, label4);
            g.drawString(label2, label3, label4 + 12); 
           
        }
    }

    
}