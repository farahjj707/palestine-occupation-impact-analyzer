package occupation;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

public class Additional extends JFrame {
     JButton mostregion, mostleast, sortp, state;
     JLabel result;
     JPanel panel;
     BorderLayout lay;

    public Additional() {
        super("Additional Function");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
lay=new BorderLayout();
        Dimension buttonSize = new Dimension(140, 40);
        panel = new JPanel();
       
        mostregion = new JButton("Most Affected Region");
        mostregion.setMaximumSize(buttonSize);
        mostleast = new JButton("Most and Least");
        mostleast.setMaximumSize(buttonSize);
        sortp = new JButton("Sorted prisoners");
        sortp.setMaximumSize(buttonSize);
        state = new JButton("View Border Status");
state.setMaximumSize(buttonSize);
        result = new JLabel();
       
        result.setHorizontalAlignment(SwingConstants.CENTER);
        result.setVerticalAlignment(SwingConstants.CENTER);
        

        panel.add(mostregion);
        panel.add(mostleast);
        panel.add(sortp);
        panel.add(state);
      
        add(result,lay.CENTER);
        

        add(panel,lay.NORTH);

        
        mostregion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (RegionData.arrayofregion.isEmpty()) {
                    result.setText("No data available.");
                    return;
                }

                String mregion = "";
                int maxImpact = -1;

                for (RegionData region : RegionData.arrayofregion) {
                    for (HealthcareImpact health : HealthcareImpact.healtharray) {
                        for (EducationImpact edu : EducationImpact.earray) {
                            if (region.region.equals(edu.region)) {
                                int impact = edu.schoolDistroyed + edu.studentDislaced;

                                if (region.region.equals(health.region)) {
                                    impact += region.warstates.prisoner + health.HospitalDestroyed +
                                            region.warstates.martyrs + region.warstates.wounded;

                                    if (impact > maxImpact) {
                                        maxImpact = impact;
                                        mregion = region.region;
                                    }
                                }
                            }
                        }
                    }
                }

                if (!mregion.isEmpty()) {
                    result.setText("Most Affected Region: " + mregion +
                            " | Total Impact: " + maxImpact);
                } else {
                    result.setText("there is no effectedregion");
                }
            }
        });

        
        mostleast.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (RegionData.arrayofregion.isEmpty()) {
                    result.setText("No data available.");
                    return;
                }

                String mostr = "", leastr = "";
                int max=0;
                int min=1000000000 ;

                for (RegionData region : RegionData.arrayofregion) {
                    if (region.warstates != null) {
                        int total = region.warstates.martyrs +
                                region.warstates.wounded + region.warstates.prisoner;

                        if (total> max) {
                            max = total;
                            mostr = region.region;
                        }

                        if (total < min) {
                            min = total;
                            leastr = region.region;
                        }
                    }
                }

                result.setText("Most Affected:" + mostr + " " + max + " people, " +
                        "Least Affected:" + leastr + " " + min + " people");
            }
        });

        
        sortp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Prisoner.arrayofprisoners.isEmpty()) {
                    result.setText("thre is no data ");
                    return;
                }

                Collections.sort(Prisoner.arrayofprisoners, new Comparator<Prisoner>() {
                    public int compare(Prisoner p1, Prisoner p2) {
                        return Integer.compare(p2.yearsInPrison, p1.yearsInPrison);
                    }
                });

                StringBuilder sb = new StringBuilder("Sorted Prisoners: ");
                for (Prisoner p : Prisoner.arrayofprisoners) {
                    sb.append(p.name).append(" : ").append(p.yearsInPrison).append(" years ");
                }
                sb.append("\n");
                result.setText(sb.toString());
            }
        });
        state.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Border.a.isEmpty()) {
                    result.setText("No border data");
                    return;
                }

                StringBuilder buffer = new StringBuilder("<html>Live Border status:<br>");
                for (Border border : Border.a) {
                    if (border.isClosed == true) 
                    	buffer.append("in "+border.region.region+" "+border.aborderName+": close <br>");
                       
                    else 
                    	buffer.append("in "+border.region.region+" "+border.aborderName+": open <br>");

                    
                }
                buffer.append("</html>");
                result.setText(buffer.toString());
            }
        });
        
       
    }
   
}