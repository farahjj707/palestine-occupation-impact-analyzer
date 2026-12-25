package occupation;

import java.util.ArrayList;

public class Wounded extends Person {
	String injuryType;
	boolean permanentDisability;
	boolean hospitalized;
	RegionData region;
	Warstates warstates;
	 public  static ArrayList<Wounded> arrayofwounded=new ArrayList<>();

Wounded( String name,int age,String i,boolean p,boolean h,RegionData r,Warstates w){
	super(name,age);
	this.injuryType=i;
	this.permanentDisability=p;
	this.hospitalized=h;
	this.region=r;
	this.warstates=w;
	arrayofwounded.add(this);
}
public void displayinfo() {
	System.out.println("the wounded person is named "+name);
	System.out.println("the wounded person's age is "+age);
	System.out.println("the wounded person injury type "+injuryType);
	if (hospitalized=true)
	System.out.println("the wounded person has a permanent disability");
	else	System.out.println("the wounded person  does not have a permanent disability");
	if (permanentDisability=true)
		System.out.println(" the wounded person  has been hospitalize");
		else	System.out.println("the wounded person is not hospitilize");
	System.out.println(" the wounded person  region is "+region.region);
	System.out.println("wounded number "+warstates.wounded);

}
public String displayinfow() {
	String h;
	String p;
	if (hospitalized=true)
		h="the wounded person has a permanent disability";
		else	h="the wounded person  does not have a permanent disability";
		if (permanentDisability=true)
			p=" the wounded person  has been hospitalize";
			else	p="the wounded person is not hospitilize";
	
return "\n"+"the wounded person is named "+name+"\n"+
	"the wounded person's age is "+age+"\n"+
	"the wounded person injury type "+injuryType+"\n"+h+"\n"+p+"\n";
	

}




public void updatestates(Wounded w) {
	this.name=w.name;
	this.age=w.age;
	this.injuryType=w.injuryType;
	this.permanentDisability=w.permanentDisability;
	this.hospitalized=w.hospitalized;
	this.region=w.region;
	this.warstates=w.warstates;
}

}
