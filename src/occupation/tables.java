package occupation;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.awt.event.*;
import java.util.HashSet;

public class tables extends JFrame {
    JTable table;
    DefaultTableModel t;
    JButton h, e, imp, chart;
    JScrollPane scrollPane;
    JPanel area; 

    public tables() {
        setTitle("tables");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        t = new DefaultTableModel();
        table = new JTable(t);
        scrollPane = new JScrollPane(table);

        area = new JPanel(new BorderLayout()); 
       area.add(scrollPane, BorderLayout.CENTER);
        add(area, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        h = new JButton("health care ");
        e = new JButton("education");
        imp = new JButton("impact");
        chart = new JButton("chart");

        buttons.add(h);
        buttons.add(e);
        buttons.add(imp);
        buttons.add(chart);
        add(buttons, BorderLayout.SOUTH);

        h.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                area.removeAll();
                area.add(scrollPane, BorderLayout.CENTER);
                area.revalidate();
                area.repaint();

                t.setRowCount(0);
                t.setColumnIdentifiers(new String[]{"region", "date", "hospital distroyed", "pietient", "state"});
                HashSet<String> chick = new HashSet<>();

                for (HealthcareImpact h : HealthcareImpact.healtharray) {
                    String key = h.region + h.data;
                    if (!chick.contains(key)) {
                        String status = (h.HospitalDestroyed >= 8 || h.intreatedPatients >= 1000) ? "not valid" : "valid";
                        t.addRow(new Object[]{h.region, h.data, h.HospitalDestroyed, h.intreatedPatients, status});
                        chick.add(key);
                    }
                }
            }
        });

        e.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                area.removeAll();
                area.add(scrollPane, BorderLayout.CENTER);
                area.revalidate();
                area.repaint();

                t.setRowCount(0);
                t.setColumnIdentifiers(new String[]{"region", "date", "schools distroyed", "student", "state"});
                HashSet<String> seen = new HashSet<>();

                for (EducationImpact e1 : EducationImpact.earray) {
                    String key = e1.region + e1.data;
                    if (!seen.contains(key)) {
                        String status = (e1.schoolDistroyed >= 8 || e1.studentDislaced >= 3000) ? " not valid" : "valid";
                        t.addRow(new Object[]{e1.region, e1.data, e1.schoolDistroyed, e1.studentDislaced, status});
                        seen.add(key);
                    }
                }
            }
        });

        imp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                area.removeAll();
                area.add(scrollPane, BorderLayout.CENTER);
                area.revalidate();
                area.repaint();

                t.setRowCount(0);
                t.setColumnIdentifiers(new String[]{"region", "date", "wounded", "prisoners", "martyrs"});
                HashSet<String> seen = new HashSet<>();

                for (RegionData r : RegionData.arrayofregion) {
                    String key = r.region +  r.data;
                    if (!seen.contains(key)) {
                        t.addRow(new Object[]{r.region, r.data, r.warstates.wounded, r.warstates.prisoner, r.warstates.martyrs});
                        seen.add(key);
                    }
                }
            }
        });

        chart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                area.removeAll();
                ArrayList<RegionData> regionList = new ArrayList<>(RegionData.arrayofregion);
                area.add(new Chart(regionList), BorderLayout.CENTER);
                area.revalidate();
                area.repaint();
            }
        });
    }
}
