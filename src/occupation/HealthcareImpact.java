package occupation;

import java.util.ArrayList;

public class HealthcareImpact extends RegionData implements ImpactAnalyzer  {
		 int HospitalDestroyed;
		 int intreatedPatients;
		 boolean status;
		 public  static ArrayList<HealthcareImpact> healtharray=new ArrayList<>();

		
		public HealthcareImpact ( RegionData b, int HospitalDestroyed,int intreatedPatients)
		{
			super(b.data,b.region,b.warstates);
			this.HospitalDestroyed=HospitalDestroyed;
			this.intreatedPatients=intreatedPatients;
			if(this.HospitalDestroyed>=8||this.intreatedPatients>=1000) status=false;
			else status=true;
			healtharray.add(this);
			
		}
		
		public void displayStats()
		{
			System.out.println("in "+region);
			System.out.println("Hospital destroyed:"+HospitalDestroyed+
					", intreted patieonts:"+intreatedPatients);
			if(status==true)System.out.println("health care is valid");
			else {
				System.out.println("health care is not valid ");
			}
			
		}
		
		public String displayState() {
			
		String m;
		if(status==true)m="health care is valid";
			else {
				m="health care is not valid ";
			}
		
			return"in "+region+"\n"+
			"Hospital destroyed:"+HospitalDestroyed+"\n"+
					", intreted patieonts:"+intreatedPatients+"\n"+m;
			
			
		}
		
		
		public void add(int a,int b)
		{
			HospitalDestroyed +=a;
			intreatedPatients+=b;
        status = HospitalDestroyed < 8 && intreatedPatients < 1000;
			
			System.out.printf("after adding the data Hospitals Destroyed:%d,intreated Patients:%d",a,b);
			if(this.HospitalDestroyed>=8||this.intreatedPatients>=1000) {status=false;
			System.out.println();
			System.out.println("so health care is not valid ");}

		}
		public void update(int c,int d)
		{
			HospitalDestroyed=c;
			intreatedPatients=d;
        status = HospitalDestroyed < 8 && intreatedPatients < 1000;
			
		//	System.out.printf("the updated data is hospitals Distroyed:%d,intreated Patients:%d",c,d);
			//if(this.HospitalDestroyed>=8||this.intreatedPatients>=1000) {status=false;
			//System.out.println();
			//System.out.println("so health care is not valid ");
			//}
		}
		public void analyzeimpact()
		{
			if(this.HospitalDestroyed>=8||this.intreatedPatients>=1000) {
				System.out.println("severe impact");
				status=false;
				return;
			}
			if(this.HospitalDestroyed>=4&&(this.HospitalDestroyed<=7)||(this.intreatedPatients>=100&&(this.intreatedPatients<1000))) {
				System.out.println("moderate impact");
				return;
			
		}
			if(this.HospitalDestroyed<4||this.intreatedPatients<100) {
				System.out.println("low impact");
				return;}
	
		}
		
		void addhealth(RegionData b,int h,int piet) {
			 HealthcareImpact bb=new HealthcareImpact(b,h,piet);
			 
		 }


}
