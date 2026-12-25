package occupation;

import java.util.ArrayList;

import javax.swing.SwingUtilities;
public class mainn {
public static void main(String args[]) {
		Warstates w1=new Warstates(180,1300,50);
		Warstates w2=new Warstates(5000,116000,899);
		Warstates w3=new Warstates(100,50,200);
		Warstates w4=new Warstates(250,220,300);
		Warstates w5=new Warstates(3000,500,300);
		Warstates w6=new Warstates(90,200,400);
		Warstates w7=new Warstates(500,1000,400);
		Warstates w8=new Warstates(5000,119000,900);
		w1.display();
		RegionData r1=new RegionData("2023","GAZA",w2);
		RegionData r2=new RegionData("2012","GAZA",w1);
		RegionData r3=new RegionData("2022","NABLUS",w3);
		RegionData r4=new RegionData("2025","TOLKAREM",w4);
		RegionData r5=new RegionData("2025","Jennen",w5);
		RegionData r6=new RegionData("2002","NABLUS",w6);
		RegionData r7=new RegionData("2002","Jennen",w7);
		
		EducationImpact e1=new EducationImpact(r1,80,700000);
		HealthcareImpact h1=new HealthcareImpact(r1,10,900000);
		EducationImpact  e2=new EducationImpact(r5,2,200);
		HealthcareImpact h2 =new HealthcareImpact(r5,2,900);
		HealthcareImpact h3=new HealthcareImpact(r7,3,250);
		Border b1=new Border(w3,"hoyara",true,r3);
		Border b2=new Border(w3,"dersharaf",true,r3);
		Border b3=new Border(w3,"al morabaa",false,r3);
		Border b4=new Border(w4,"jbara",false,r4);
		Border b5=new Border(w4,"artah",true,r3);
		Border b6=new Border(w5,"aljalama",true,r5);
		Border b7=new Border(w4,"alteba",true,r4);
		Border b8=new Border(w5,"al taneeb",false,r5);
		
		Martyr m1=new Martyr("ahmad",55,"9/8/2000","hunger",r1,w2);
		Prisoner p1=new Prisoner("kalid",80,15,true,w6,r6);
		Prisoner p2=new Prisoner("rami",70,19,true,w7,r7);

		Wounded wo1=new Wounded("sami",30,"illness",true,false,r2,w1);
		Wounded wo2=new Wounded("samer",60,"gun fire",false,false,r7,w7);

		
		b1.displayStatus();
		h1.add(4, 80);
		h2.update(9, 884);
		e1.analyzeimpact();
		e2.display();	
		h3.add(4, 80);
		h3.update(4,284);
		h2.analyzeimpact();
		h1.displayStats();
		m1.displayinfo();
	p1.displayinfo();
		
		wo1.displayinfo();
		r1.get();
		r1.updateState(w8);
		r2.get();
		p2.displayinfo();
		wo1.updatestates(wo2);
		wo1.displayinfo();
		
	new WarImpact().setVisible(true);
		
	new warimpact2().setVisible(true);
		
new tables().setVisible(true);
		new Additional().setVisible(true);
}

}
