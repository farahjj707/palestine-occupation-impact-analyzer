package occupation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class WarImpact extends JFrame {
    JComboBox<String> regionCombo, dateCombo;
    JTextField reg, dat, mm, ww, pp;
    JTextArea viewArea;
    JButton bAdd, bEdit, bDelete, bView;

    public WarImpact() {
        setTitle("War Impact Data");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        regionCombo = new JComboBox<>();
        dateCombo = new JComboBox<>();
        updatetheboxes();

        regionCombo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updatedate();
            }
        });

        reg = new JTextField(8);
        dat = new JTextField(8);
        mm = new JTextField(5);
        ww = new JTextField(5);
        pp = new JTextField(5);

        bAdd = new JButton("Add");
        bEdit = new JButton("Edit");
        bDelete = new JButton("Delete");
        bView = new JButton("View");

        viewArea = new JTextArea(10, 45);
        viewArea.setEditable(false);

        add(new JLabel("new region:"));
        add(reg);
        add(new JLabel("new date:"));
        add(dat);
        add(new JLabel("Martyrs:"));
        add(mm);
        add(new JLabel("Wounded:"));
        add(ww);
        add(new JLabel("Prisoners:"));
        add(pp);
        add(bAdd);

        add(new JLabel(" Region:"));
        add(regionCombo);
        add(new JLabel(" Date:"));
        add(dateCombo);
        add(bEdit);
        add(bDelete);
        add(bView);
        add(new JScrollPane(viewArea));

        bAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String region = reg.getText();
                String date = dat.getText();

                if (region.isEmpty() || date.isEmpty()) {
                    viewArea.setText("Region or Date can't be empty.");
                    return;
                }

                for (RegionData r : RegionData.arrayofregion) {
                    if (r.region.equalsIgnoreCase(region) && r.data.equalsIgnoreCase(date)) {
                        JOptionPane.showMessageDialog(null, "This region and date already exist.");
                        return;
                    }
                }

                int c = JOptionPane.showConfirmDialog(null, "Are you sure you want to add this  region ?", "Confirm Add", JOptionPane.YES_NO_OPTION);
                if (c != JOptionPane.YES_OPTION) return;

                try {
                    int m = Integer.parseInt(mm.getText());
                    int w = Integer.parseInt(ww.getText());
                    int p = Integer.parseInt(pp.getText());
                    if(m<0||w<0||p<0)throw new NumberFormatException();
                    RegionData newRegion = new RegionData(date, region, new Warstates(m, w, p));
                    viewArea.setText("Added:\n" + newRegion);
                    updatetheboxes();
                } catch (NumberFormatException ex) {
                    viewArea.setText("please enter positive and valid  numbers.");
                }
            }
        });

        bEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedRegion = (String) regionCombo.getSelectedItem();
                String selectedDate = (String) dateCombo.getSelectedItem();

                for (RegionData r : RegionData.arrayofregion) {
                    if (r.region.equalsIgnoreCase(selectedRegion) && r.data.equalsIgnoreCase(selectedDate)) {
                        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to edit this region ?", "Confirm Edit", JOptionPane.YES_NO_OPTION);
                        if (confirm != JOptionPane.YES_OPTION) return;

                        try {
                            int m = Integer.parseInt(mm.getText());
                            int w = Integer.parseInt(ww.getText());
                            int p = Integer.parseInt(pp.getText());
                            if(m<0||w<0||p<0)throw new NumberFormatException();
                            r.updateState(new Warstates(m, w, p));
                            viewArea.setText("Updated:\n" + r);
                        } catch (NumberFormatException ex) {
                            viewArea.setText("Please enter positive and  valid numbers.");
                        }
                        return;
                    }
                }
                JOptionPane.showMessageDialog(null, "This data does not exist to edit.");
            }
        });

        bDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedr = (String) regionCombo.getSelectedItem();
                String selectedD = (String) dateCombo.getSelectedItem();

                for (int j = 0; j < RegionData.arrayofregion.size(); j++) {
                    RegionData r = RegionData.arrayofregion.get(j);
                    if (r.region.equals(selectedr) && r.data.equals(selectedD)) {
                        int c = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this region?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                        if (c != JOptionPane.YES_OPTION) return;

                        RegionData.arrayofregion.remove(j);
                        viewArea.setText("Deleted:\n" + r);
                        updatetheboxes();
                        return;
                    }
                }

                JOptionPane.showMessageDialog(null, "This data does not exist to delete.");
            }
        });

        bView.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                StringBuilder sb = new StringBuilder();
                Set<String> p = new HashSet<>();
                for (RegionData r : RegionData.arrayofregion) {
                    String flag = r.region + r.data;
                    if (!p.contains(flag)) {
                        sb.append(r.toString()).append("\n");
                        p.add(flag);
                    }
                }
                viewArea.setText(sb.toString());
            }
        });
    }

    private void updatetheboxes() {
        Set<String> regions = new HashSet<>();
        for (RegionData r : RegionData.arrayofregion) {
            regions.add(r.region);
        }
        regionCombo.removeAllItems();
        for (String region : regions) {
            regionCombo.addItem(region);
        }
        updatedate();
    }

    private void updatedate() {
        String selected = (String) regionCombo.getSelectedItem();
        if (selected == null) return;
        Set<String> dates = new HashSet<>();
        for (RegionData r : RegionData.arrayofregion) {
            if (r.region.equals(selected)) {
                dates.add(r.data);
            }
        }
        dateCombo.removeAllItems();
        for (String date : dates) {
            dateCombo.addItem(date);
        }
    }
}