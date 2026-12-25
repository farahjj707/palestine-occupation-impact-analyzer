package occupation;

import java.util.ArrayList;

public class EducationImpact extends RegionData implements ImpactAnalyzer  {
	 int schoolDistroyed;
     int studentDislaced;
	 boolean status;
	 public  static ArrayList<EducationImpact> earray=new ArrayList<>();
	public EducationImpact ( RegionData b,int schoolDistroyed,int studentDislaced)
	{
		super(b.data,b.region,b.warstates);
		this.schoolDistroyed=schoolDistroyed;
		this.studentDislaced=studentDislaced;
		if(this.schoolDistroyed>=8||this.studentDislaced>=3000) status=false;
		else status=true;
		earray.add(this);
	}
	
	
	public void display()
	{
		System.out.print("in "+this.region);
		System.out.println(" number of school distroyed "+schoolDistroyed+
				" number of student Dislaced "+studentDislaced);
		if(this.schoolDistroyed>=8||this.studentDislaced>=3000) {
			status=false;
			//System.out.println();

			System.out.println("so education is not valid");
		}
	}
	public String displayGUI()
	{
		String n;if(this.schoolDistroyed>=8||this.studentDislaced>=3000) 
			n="education is not valid";
	
		else n=" education is valid";
		return"in "+this.region+"\n"+
		" number of school distroyed "+schoolDistroyed+"\n"+
				" number of student Dislaced "+studentDislaced+"\n"+n;
		
		
		
		

		


		
	}
	
	
	
	public void add(int a,int b)
	{
		schoolDistroyed+=a;
		studentDislaced+=b;
        status = schoolDistroyed < 8 && studentDislaced < 3000;
		
		System.out.printf("after adding the data schools Distroyed:%d,students Dislaced:%d",a,b);
		if(this.schoolDistroyed>=8||this.studentDislaced>=3000) {
			status=false;
			System.out.println();

			System.out.println("so education is not valid");
		}

	}
	public void update(int c,int d)
	{
		schoolDistroyed=c;
		studentDislaced=d;
        status = schoolDistroyed < 8 && studentDislaced < 3000;
		
		System.out.printf("the updated data is schools Distroyed:%d,students Dislaced:%d",c,d);
		if(this.schoolDistroyed>=8||this.studentDislaced>=3000) {
			status=false;
			System.out.println();
			System.out.println("so education is not valid");
		}
	}
	public void analyzeimpact()
	{
		if(this.schoolDistroyed>=8||this.studentDislaced>=3000) {
			System.out.println("severe impact");
			status=false;
			System.out.println("education is not valid");
			return;
		}
		if(this.schoolDistroyed>=4&&(this.schoolDistroyed<=7)||(this.studentDislaced>=500&&(this.studentDislaced<3000))) {
			System.out.println("moderate impact");
			return;
		
	}
		if((this.schoolDistroyed<=4)||this.studentDislaced<=500) {
			System.out.println("low impact");
			return;}
	}
	 void addedu(RegionData b,int s,int stu) {
		 EducationImpact bb=new EducationImpact(b,s,stu);
		 
	 }
		
}
