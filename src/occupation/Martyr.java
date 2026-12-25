package occupation;

import java.util.ArrayList;

public class Martyr extends Person {
String dateOfDeath;
String cause;
RegionData region;
Warstates warstates;
public  static ArrayList<Martyr> arrayofmartyr=new ArrayList<>();

Martyr(String name,int age,String d,String c,RegionData r,Warstates w){
super(name,age);
this.dateOfDeath=d;
this.cause=c;
this.region=r;
this.warstates=w;
arrayofmartyr.add(this);
}
public void displayinfo() {
	System.out.println("Martyr name: "+name);
	System.out.println("Martyr age: "+age);
	System.out.println("death cause: "+cause);
	System.out.println("date of death: "+dateOfDeath);
	System.out.println("region: "+region.region);
	System.out.print("number of martyt: "+ warstates.martyrs);


}
public String displayinfom() {
	return"Martyr name: "+name+"\n"+
	"Martyr age: "+age+"\n"+
	"death cause: "+cause+"\n"+
	"date of death: "+dateOfDeath
	;


}


}
