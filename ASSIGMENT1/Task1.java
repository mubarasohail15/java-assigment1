import java.util.Scanner;
	public class Task1{
	public static void main (String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the no.of units consumed from solar system");
	double solarunits=sc.nextInt();
	System.out.println("enter the no.of units consumed from electrical company");
	double companyunits=sc.nextInt();
	double totalunits=solarunits+companyunits;
	System.out.println("totalunits="+ totalunits);
	double solarcost=7*solarunits;
	System.out.println("solarcost="+ solarcost);
	double electricitycost=60*companyunits;
	System.out.println("electricitycost="+ electricitycost);
	double totalbill=totalunits*60;
	System.out.println("totalbill="+ totalbill);
	double actualbill=solarcost+electricitycost;
	System.out.println("actualbill="+ actualbill);
	double totalsavings=totalbill-actualbill;
	System.out.println("totalsavings="+ totalsavings);
}
}
	
	

	

