package occupation;

import java.util.ArrayList;

public class RegionData {
	  String data;
	  String region;
	  Warstates warstates;
	 public  static ArrayList<RegionData> arrayofregion=new ArrayList<>();
	RegionData(String d,String r,Warstates w){
		this.data=d;
		this.region=r;
		this.warstates=w;
		if (getClass() == RegionData.class) arrayofregion.add(this);
	}
	public void get()
	{
		System.out.println("the date is "+data+" the region is "+region);
		warstates.display();
	}
	public void addregion(String rregion,String ddata,int m,int w,int p)
	{
		Warstates k=new Warstates(m,w,p);
		RegionData b=new RegionData(ddata,rregion,k);
		
		
	}
	public void updateState(Warstates newWarStats)
	{
		this.warstates=newWarStats;
	}
	public String toString() {
		return"Region: "+region+" ,Data: "+data+" ,Stata:"+warstates.wounded+" ,"+warstates.prisoner+" ,"+warstates.martyrs;
	}


}
