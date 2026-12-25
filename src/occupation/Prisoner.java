package occupation;

import java.util.ArrayList;

public class Prisoner extends Person {
	int yearsInPrison;
	boolean released;
	Warstates warstates;
	RegionData region;
	 public  static ArrayList<Prisoner> arrayofprisoners=new ArrayList<>();

	
Prisoner(String name,int age,int y,boolean n,Warstates w,RegionData r){
	super(name,age);
	yearsInPrison=y;
	released=n;
	region=r;
	warstates=w;
	arrayofprisoners.add(this);
}
public void displayinfo() {
	System.out.println("prisoner name "+ name);
	System.out.println("prisoner age "+age);
	System.out.println("years in prison "+yearsInPrison);
	System.out.println("the prisinor is from "+region.region);
if(released==false) {
	System.out.print("prisoner is still in prison ");
}
else	System.out.println("The prisoner has been released ");

	System.out.println("The number of prisoners "+warstates.prisoner);

}
public String displaypri() {
	String m;
	if(released==false) {
		m="prisoner is still in prison ";
	}
	else	m="The prisoner has been released ";
	return"\n"+"prisoner name "+ name+"\n"+
	"prisoner age "+age+"\n"+
	"years in prison "+yearsInPrison+"\n"+m;}

public void updatestate(Prisoner b) {
	
	this.name=b.name;
	this.age=b.age;
	this.yearsInPrison=b.yearsInPrison;
	this.released=b.released;
	this.warstates=b.warstates;
	this.region=b.region;
}
}
