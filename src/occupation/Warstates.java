package occupation;

public class Warstates {
	int martyrs;
	int wounded;
	int prisoner;

	
	Warstates(int m,int w,int p){
		martyrs=m;
		wounded=w;
		prisoner=p;
	}
	 public Warstates() {
		// TODO Auto-generated constructor stub
	}
	public void add(int mar,int woun,int pris) {
		 this.martyrs+=mar;
		 this.wounded+=woun;
		 this.prisoner+=pris;
	 }
	 public void update(int mar,int wound,int pris) {
		 this.martyrs=mar;
		 this.wounded=wound;
		 this.prisoner=pris;
		 
	 }
	 public void display() {
		 System.out.println("number of martyrs:"+this.martyrs);
		 System.out.println("number of wounded:"+this.wounded);
		 System.out.println("number of prisoner:"+this.prisoner);

		 
	 }
	 
}
