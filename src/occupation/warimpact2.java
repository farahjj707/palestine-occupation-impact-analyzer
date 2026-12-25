package occupation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class warimpact2 extends JFrame {
     JComboBox<String> regionComboBox;
     JComboBox<String> dateComboBox;
     JButton nextButton;
     JPanel main2panel;
     openclose t;

    public warimpact2() {
        setTitle("Select Region and Date");
        setSize(600, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        main2panel = new JPanel(new GridLayout(3, 2, 0, 0));
        add(main2panel);

        Set<String> unique = new HashSet<>();
        for (RegionData r : RegionData.arrayofregion) {
            unique.add(r.region);
        }

        regionComboBox = new JComboBox<>(unique.toArray(new String[0]));
        dateComboBox = new JComboBox<>();

        regionComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	dateComboBox.removeAllItems();
                String selectedRegion = (String) regionComboBox.getSelectedItem();
                Set<String> uniquedate = new HashSet<>();

                for (RegionData r : RegionData.arrayofregion) {
                    if (r.region.equals(selectedRegion) && uniquedate.add(r.data)) {
                        dateComboBox.addItem(r.data);
                    }
                }
            }
        });

        nextButton = new JButton("NEXT");
        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showPanel();
            }
        });

        main2panel.add(new JLabel("Choose region:"));
        main2panel.add(regionComboBox);
        main2panel.add(new JLabel("Choose date:"));
        main2panel.add(dateComboBox);
        main2panel.add(new JLabel());
        main2panel.add(nextButton);

        setVisible(true);
    }


    void showPanel() {
        getContentPane().removeAll();
        revalidate();
        repaint();

        JPanel buttons2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        Dimension buttonSize = new Dimension(140, 40);

        JButton hospital = new JButton("Health");
        hospital.setPreferredSize(buttonSize);

        JButton education = new JButton("Education");
        education.setPreferredSize(buttonSize);

        JButton borders = new JButton("Borders");
        borders.setPreferredSize(buttonSize);

        JButton warstates = new JButton("Effected People");
        warstates.setPreferredSize(buttonSize);

        Icon bug1 = new ImageIcon(new ImageIcon(getClass().getResource("boeder.png")).getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));
        Icon bug2 = new ImageIcon(new ImageIcon(getClass().getResource("hospital.png")).getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));
        Icon bug3 = new ImageIcon(new ImageIcon(getClass().getResource("school.png")).getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));
        Icon bug4 = new ImageIcon(new ImageIcon(getClass().getResource("warstate.png")).getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));

       
        JLabel b1 = new JLabel(bug1);
        JLabel b2 = new JLabel(bug2);
        JLabel b3 = new JLabel(bug3);
        JLabel b4 = new JLabel(bug4);

        JPanel j1 = new JPanel();
        j1.add(b2);
        j1.add(hospital);
        JPanel j2 = new JPanel();
        j2.add(b3);
        j2.add(education);
        JPanel j3 = new JPanel(); 
        j3.add(b1); 
        j3.add(borders);
        JPanel j4 = new JPanel();
        j4.add(b4);
        j4.add(warstates);

        buttons2.add(j1);
        buttons2.add(j2);
        buttons2.add(j3);
        buttons2.add(j4);

        add(buttons2, BorderLayout.CENTER);


        hospital.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JPanel healthPanel = new JPanel();
               healthPanel.setLayout(new BoxLayout(healthPanel, BoxLayout.Y_AXIS));

                JButton add = new JButton("add");
                JButton edit = new JButton("edit");
                JButton display = new JButton("display");
                add.setMaximumSize(buttonSize);
                edit.setMaximumSize(buttonSize);
                display.setMaximumSize(buttonSize);

                add.setAlignmentX(Component.CENTER_ALIGNMENT);
                edit.setAlignmentX(Component.CENTER_ALIGNMENT);
                display.setAlignmentX(Component.CENTER_ALIGNMENT);

                JTextArea viewArea = new JTextArea(15, 40);
                viewArea.setEditable(false);
           
                healthPanel.add(add);
                healthPanel.add(edit);
                healthPanel.add(display);
               


                add.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                    	
                        String selectedRegion = (String) regionComboBox.getSelectedItem();
                        String selectedDate = (String) dateComboBox.getSelectedItem();

                        JLabel h = new JLabel("Enter the added hospitals:");
                        JTextField hos = new JTextField(10);
                        JLabel p = new JLabel("Enter the added patients:");
                        JTextField pie = new JTextField(10);
                        JButton j = new JButton("ok");

                        healthPanel.add(h);
                        healthPanel.add(hos);
                        healthPanel.add(p);
                        healthPanel.add(pie);
                        healthPanel.add(j);
                        healthPanel.revalidate();
                        healthPanel.repaint();

                        j.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                String hh = hos.getText();
                                String pp = pie.getText();

                                if (hh.isEmpty() || pp.isEmpty()) {
                                    JOptionPane.showMessageDialog(null, "Enter all fields.");
                                    return;
                                }

                                int nh, np;
                                try {
                                    nh = Integer.parseInt(hh);
                                    np = Integer.parseInt(pp);
                                    if (nh < 0 || np < 0) throw new NumberFormatException();
                                } catch (NumberFormatException ex) {
                                    JOptionPane.showMessageDialog(null, "Enter positive numbers.");
                                    return;
                                }

                                boolean isin = false;

                                for (RegionData r : RegionData.arrayofregion) {
                                    if (r.region.equals(selectedRegion) && r.data.equals(selectedDate)) {
                                        for (HealthcareImpact y : HealthcareImpact.healtharray) {
                                            if (y.region.equals(r.region) && y.data.equals(r.data)) {
                                                y.add(nh, np);
                                                JOptionPane.showMessageDialog(null, "The numbers are added.");
                                                isin = true;
                                                break;
                                            }
                                        }

                                        if (!isin) {
                                            HealthcareImpact c = new HealthcareImpact(r, nh, np); 
                                            JOptionPane.showMessageDialog(null, "New healthcare entry created.");
                                        }

                                        break;
                                    }
                                }
                            }
                        });
                    }
                });

                edit.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        boolean isin = false;
                        String selectedr = (String) regionComboBox.getSelectedItem();
                        String selectedd = (String) dateComboBox.getSelectedItem();

                        for (RegionData r : RegionData.arrayofregion) {
                            if (r.region.equals(selectedr) && r.data.equals(selectedd)) {
                                for (HealthcareImpact y : HealthcareImpact.healtharray) {
                                    if (y.region.equals(r.region) && y.data.equals(r.data)) {
                                        isin = true;

                                        JLabel h = new JLabel("Enter the number of hospitals:");
                                        JTextField hospitals = new JTextField(10);
                                        JLabel p = new JLabel("Enter the number of patients:");
                                        JTextField pie = new JTextField(10);
                                        JButton j = new JButton("ok");

                                        healthPanel.add(h);
                                        healthPanel.add(hospitals);
                                        healthPanel.add(p);
                                        healthPanel.add(pie);
                                        healthPanel.add(j);
                                        healthPanel.revalidate();
                                        healthPanel.repaint();
                                        

                                        j.addActionListener(new ActionListener() {
                                            public void actionPerformed(ActionEvent e) {
                                                String hos = hospitals.getText();
                                                String pp = pie.getText();                                    
                                                JOptionPane.showMessageDialog(null, " the number are edited");
                                         
                                    
                                            try {
                                               int  nh = Integer.parseInt(hos);
                                               int np = Integer.parseInt(pp);
                                               y. update(nh,np);
                                               
                                                if (nh < 0 || np < 0) throw new NumberFormatException();
                                            } catch (NumberFormatException ex) {
                                                JOptionPane.showMessageDialog(null, "Enter positive numbers.");
                                                return;
                                            }

                                            }
                                        });
                                    }
                                }
                                if (!isin) JOptionPane.showMessageDialog(null, "there is no object to edit");
                                break;
                            }
                        }
                    }
                });

                display.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        boolean isin = false;
                        healthPanel.add(viewArea);

                        String selectedr = (String) regionComboBox.getSelectedItem();
                        String selectedd = (String) dateComboBox.getSelectedItem();

                        for (RegionData r : RegionData.arrayofregion) {
                            if (r.region.equals(selectedr) && r.data.equals(selectedd)) {
                                for (HealthcareImpact y : HealthcareImpact.healtharray) {
                                    if (y.region.equals(r.region) && y.data.equals(r.data)) {
                                        viewArea.setText(y.displayState());
                                        isin = true;
                                    }
                                }
                                if (!isin) JOptionPane.showMessageDialog(null, "there is no obj to display");
                                break;
                            }
                        }
                    }
                });

                
                JButton back = new JButton("Back");
                back.setMaximumSize(buttonSize);

                back.setAlignmentX(Component.CENTER_ALIGNMENT);
                back.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        getContentPane().removeAll();
                        add(main2panel);
                        revalidate();
                        repaint();
                    }
                });

                healthPanel.add(back);
                switchPanel(healthPanel);
            }
        });
    

        education.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JPanel educationpanel = new JPanel();
                educationpanel.setLayout(new BoxLayout(educationpanel, BoxLayout.Y_AXIS));

                JButton add = new JButton("add");
                JButton edit = new JButton("edit");
                JButton display = new JButton("display");
                add.setMaximumSize(buttonSize);
                edit.setMaximumSize(buttonSize);
                display.setMaximumSize(buttonSize);

                add.setAlignmentX(Component.CENTER_ALIGNMENT);
                edit.setAlignmentX(Component.CENTER_ALIGNMENT);
                display.setAlignmentX(Component.CENTER_ALIGNMENT);

                JTextArea viewArea = new JTextArea(15, 40);
                viewArea.setEditable(false);
           
                educationpanel.add(add);
                educationpanel.add(edit);
                educationpanel.add(display);
               
                add.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        String selectedRegion = (String) regionComboBox.getSelectedItem();
                        String selectedDate = (String) dateComboBox.getSelectedItem();

                        JLabel labels = new JLabel("Enter the added schools");
                        JTextField school = new JTextField(10);
                        JLabel labelstu = new JLabel("Enter the added student:");
                        JTextField student = new JTextField(10);
                        JButton j = new JButton("ok");

                        educationpanel.add(labels);
                        educationpanel.add(school);
                        educationpanel.add(labelstu);
                        educationpanel.add(student);
                        educationpanel.add(j);
                        educationpanel.revalidate();
                        educationpanel.repaint();

                        j.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                String nums = school.getText();
                                String numstu = student.getText();

                                if (nums.isEmpty() || numstu.isEmpty()) {
                                    JOptionPane.showMessageDialog(null, "Enter all fields.");
                                    return;
                                }

                                int s, stu;
                                try {
                                    s = Integer.parseInt(nums);
                                    stu = Integer.parseInt(numstu);
                                    if (s < 0 || stu < 0) throw new NumberFormatException();
                                } catch (NumberFormatException ex) {
                                    JOptionPane.showMessageDialog(null, "Enter valid positive numbers.");
                                    return;
                                }

                                boolean isin = false;

                                for (RegionData r : RegionData.arrayofregion) {
                                    if (r.region.equals(selectedRegion) && r.data.equals(selectedDate)) {
                                        for (EducationImpact y : EducationImpact.earray) {
                                            if (y.region.equals(r.region) && y.data.equals(r.data)) {
                                                y.add(s, stu);
                                                JOptionPane.showMessageDialog(null, "The numbers are added.");
                                                isin = true;
                                                break;
                                            }
                                        }

                                        if (!isin) {
                                            EducationImpact newImpact = new EducationImpact(r, s, stu);
                                            JOptionPane.showMessageDialog(null, "New education impact created and numbers added.");
                                        }

                                        break;
                                    }
                                }
                            }
                        });
                    }
                });
                edit.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        boolean isin = false;
                        String selectedRegion = (String) regionComboBox.getSelectedItem();
                        String selectedDate = (String) dateComboBox.getSelectedItem();

                        for (RegionData r : RegionData.arrayofregion) {
                            if (r.region.equals(selectedRegion) && r.data.equals(selectedDate)) {
                                for (EducationImpact y : EducationImpact.earray) {
                                    if (y.region.equals(r.region) && y.data.equals(r.data)) {
                                        isin = true;

                                        JLabel labels = new JLabel("Enter the number of schools:");
                                        JTextField school = new JTextField(10);
                                        JLabel labelstu = new JLabel("Enter the number of student:");
                                        JTextField student = new JTextField(10);
                                        JButton j = new JButton("ok");

                                        educationpanel.add(labels);
                                        educationpanel.add(school);
                                        educationpanel.add(labelstu);
                                        educationpanel.add(student);
                                        educationpanel.add(j);
                                        educationpanel.revalidate();
                                        educationpanel.repaint();

                                        j.addActionListener(new ActionListener() {
                                            public void actionPerformed(ActionEvent e) {
                                                String sc = school.getText();
                                                String stu = student.getText();

                                               
                                                try {
                                                  int  s = Integer.parseInt(sc);
                                                  int  st = Integer.parseInt(stu);
                                                  y.update(s, st);
                                                  JOptionPane.showMessageDialog(null, "Edited");
                                                    if (s < 0 || st < 0) throw new NumberFormatException();
                                                } catch (NumberFormatException ex) {
                                                    JOptionPane.showMessageDialog(null, "Enter valid positive numbers.");
                                                    return;
                                                }

                                               
                                            }
                                        });

                                        break; 
                                    }
                                }
                                break;
                            }
                        }
                        if (!isin) JOptionPane.showMessageDialog(null, "there is no object to edit");
                    }
                });

                display.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        boolean isin = false;
                        educationpanel.add(viewArea);


                        String selectedRegion = (String) regionComboBox.getSelectedItem();
                        String selectedDate = (String) dateComboBox.getSelectedItem();

                        for (RegionData r : RegionData.arrayofregion) {
                            if (r.region.equals(selectedRegion) && r.data.equals(selectedDate)) {
                                for (EducationImpact y : EducationImpact.earray) {
                                    if (y.region.equals(r.region) && y.data.equals(r.data)) {
                                        viewArea.setText(y.displayGUI());
                                        isin = true;
                                    }
                                }
                                if (!isin) JOptionPane.showMessageDialog(null, "there is no obj to display");
                                break;
                            }
                        }
                    }
                });
                JButton back = new JButton("Back");
                back.setMaximumSize(buttonSize);

                back.setAlignmentX(Component.CENTER_ALIGNMENT);
                back.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        getContentPane().removeAll();
                        add(main2panel);
                        revalidate();
                        repaint();
                    }
                });

                educationpanel.add(back);
                switchPanel(educationpanel);
            }
        });
            
        
        borders.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JPanel border = new JPanel();
                border.setLayout(new BoxLayout(border, BoxLayout.Y_AXIS));

                String selected = (String) regionComboBox.getSelectedItem();

                ArrayList<JLabel> labels = new ArrayList<>();
                ArrayList<Border> borders = new ArrayList<>();

                for (Border b : Border.a) {
                    if (b.region.region.equals(selected)) {
                        JLabel label = new JLabel(b.displayStatusongUI());
                        labels.add(label);
                        borders.add(b);
                        border.add(label);
                    }
                }

                if (labels.isEmpty()) {
                    JLabel n = new JLabel("No borders found for this region.");
                    border.add(n);
                } else {
                    openclose t = new openclose(labels, borders);
                    t.start();
                }
                JButton addButton = new JButton("Add Border");
                border.add(addButton);

                addButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        JPanel newborder = new JPanel();
                        JTextField nameField = new JTextField(10);
                        JCheckBox closedCheck = new JCheckBox("Closed");
                        JButton j = new JButton("ok");

                        newborder.add(new JLabel("Name:"));
                        newborder.add(nameField);
                        newborder.add(closedCheck);
                        newborder.add(j);
                        border.add(newborder);
                      
                        j.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                String name = nameField.getText();
                                boolean isClosed = closedCheck.isSelected();

                                if (!name.isEmpty()) {
                                    RegionData nn = null;
                                    for (RegionData r : RegionData.arrayofregion) {
                                        if (r.region.equals(selected)) {
                                            nn = r;
                                            break;
                                        }
                                    }

                                    if (nn != null) {
                                        Border newBorder = new Border(nn.warstates, name, isClosed, nn);
                                          
                                        JLabel newLabel = new JLabel(newBorder.displayStatusongUI());
                                        labels.add(newLabel);
                                        borders.add(newBorder);
                                        border.add(newLabel);
                                        border.revalidate();
                                        border.repaint();
                                    }
                                }
                            }
                        });
                    }
                });

                JButton back = new JButton("Back");
                back.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        getContentPane().removeAll();
                        add(main2panel);
                        revalidate();
                        repaint();
                    }
                });

                border.add(back);
                switchPanel(border);
            }
        });

        
        warstates.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JPanel victimsPanel = new JPanel();
                victimsPanel.setLayout(new BoxLayout(victimsPanel, BoxLayout.Y_AXIS));

                JButton update = new JButton("Update");
                JButton display = new JButton("Display");

                JPanel buttonsPanel = new JPanel();
                buttonsPanel.add(update);
                buttonsPanel.add(display);

                victimsPanel.add(buttonsPanel);

                
                JPanel temp = new JPanel();
                temp.setLayout(new BoxLayout(temp, BoxLayout.Y_AXIS));
                victimsPanel.add(temp);

               
                update.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        temp.removeAll();

                        String selectedRegion = (String) regionComboBox.getSelectedItem();
                        String selectedDate = (String) dateComboBox.getSelectedItem();

                        JLabel numm = new JLabel("Enter the number of martyrs:");
                        JTextField m = new JTextField(10);
                        JLabel numw = new JLabel("Enter the number of wounded:");
                        JTextField w = new JTextField(10);
                        JLabel nump = new JLabel("Enter the number of prisoners:");
                        JTextField p = new JTextField(10);

                        JPanel j1 = new JPanel();
                        JPanel j2 = new JPanel();
                        JPanel j3 = new JPanel();
                        j1.add(numm); j1.add(m);
                        j2.add(numw); j2.add(w);
                        j3.add(nump); j3.add(p);

                        JButton ok = new JButton("OK");
                     
                        temp.add(j1);
                        temp.add(j2);
                        temp.add(j3);
                        temp.add(ok);
                       
                        ok.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                try {
                                    String mm = m.getText();
                                    String ww = w.getText();
                                    String pp = p.getText();

                                    if (mm.isEmpty() || ww.isEmpty() || pp.isEmpty()) {
                                        JOptionPane.showMessageDialog(null, "All fields are required.");
                                        return;
                                    }

                                    int nm = Integer.parseInt(mm);
                                    int nw = Integer.parseInt(ww);
                                    int np = Integer.parseInt(pp);

                                    if (nm < 0 || nw < 0 || np < 0) {
                                        JOptionPane.showMessageDialog(null, "Values must be positive.");
                                        return;
                                    }

                                    boolean found = false;
                                    for (RegionData r : RegionData.arrayofregion) {
                                        if (r.region.equals(selectedRegion) && r.data.equals(selectedDate)) {
                                            r.updateState(new Warstates(nm, nw, np));
                                            JOptionPane.showMessageDialog(null, "The numbers have been updated.");
                                            found = true;
                                            break;
                                        }
                                    }

                                    if (!found) {
                                        JOptionPane.showMessageDialog(null, "Region with given date not found.");
                                    }

                                } catch (NumberFormatException ex) {
                                    JOptionPane.showMessageDialog(null, "Please enter valid numeric values.");
                                }
                            }
                        });

                        

                        victimsPanel.revalidate();
                        victimsPanel.repaint();
                    }
                });

               
                display.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        temp.removeAll();

                        JTextArea viewArea = new JTextArea(15, 40);
                        viewArea.setEditable(false);
                        JScrollPane scrolling = new JScrollPane(viewArea);
                       
                        temp.add(scrolling);
                      

                        String selectedRegion = (String) regionComboBox.getSelectedItem();
                        String selectedDate = (String) dateComboBox.getSelectedItem();
                        viewArea.setText("");

                        boolean found = false;
                        for (RegionData r : RegionData.arrayofregion) {
                            if (r.region.equals(selectedRegion) && r.data.equals(selectedDate)) {
                                found = true;
                                if (r.warstates != null) {
                                    viewArea.append(r.toString() + "\n");
                                    for (Martyr m : Martyr.arrayofmartyr) {
                                        if (m.region == r) viewArea.append(m.displayinfom());
                                    }
                                    for (Wounded w : Wounded.arrayofwounded) {
                                        if (w.region == r) viewArea.append(w.displayinfow());
                                    }
                                    for (Prisoner n : Prisoner.arrayofprisoners) {
                                        if (n.region == r) viewArea.append(n.displaypri());
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(null, "No data available.");
                                }
                                break;
                            }
                        }
                        if (!found) {
                            JOptionPane.showMessageDialog(null, "Region with given date not found.");
                        }

                        
                        victimsPanel.revalidate();
                        victimsPanel.repaint();
                    }
                });
                JButton back = new JButton("Back");
                back.setMaximumSize(buttonSize);

                back.setAlignmentX(Component.CENTER_ALIGNMENT);
                back.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        getContentPane().removeAll();
                        add(main2panel);
                        revalidate();
                        repaint();
                    }
                });

                victimsPanel.add(back);
                switchPanel(victimsPanel);
            }
        });
j1.add(hospital);
j1.add(b2);
j2.add(education);
j2.add(b3);
j3.add(borders);
j3.add(b1);
j4.add(warstates);
j4.add(b4);
        buttons2.add(j1);
        buttons2.add(j2);
        buttons2.add(j3);
        buttons2.add(j4);


        add(buttons2);
        revalidate();
        repaint();
    }

    private void switchPanel(JPanel panel) {
        getContentPane().removeAll();
        add(panel);
        revalidate();
        repaint();
    }
}