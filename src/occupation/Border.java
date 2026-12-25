package occupation;

import java.util.ArrayList;

public class Border extends RegionData  {
	 String aborderName;
	  boolean isClosed;
	 RegionData region;
	  static ArrayList<Border> a=new ArrayList<Border>();

	public Border(  Warstates w,String aborderName,boolean isClosed,RegionData r)
	{
		super(r.data,r.region,r.warstates);
		this.aborderName=aborderName;
		this.isClosed=isClosed;
		region=r;
		a.add(this);
	
		
	}
	public  void displayStatus()
	{
		System.out.println("in "+region.region );
		System.out.println("border: "+aborderName+" is"+(isClosed ? " closed" : " open"));
	}
	
	public  String displayStatusongUI()
	{
		String g;
		if (isClosed==true)g="close";
		else g="open";
		
		return "in "+region.region+"\n"
		+"border: "+aborderName+" is"+g;
	}
	
	
	
	
	public void update(Border n) {
		this.aborderName=n.aborderName;
		this.isClosed=n.isClosed;
		this.region=n.region;
		
	}

}


