import java.util.Scanner;*\
public class dd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=0;
		int i=0;
		int j=0;
		int sum=0;
		System.out.print("Enter number :");
		n=Integer.parseInt(sc.nextLine());
		int a[]=new int [n];
		for (i=0;i<n;i++)
		{
			a[i]=Integer.parseInt(sc.nextLine());
			sum=sum+a[i];
		}
		
		
		
		
		

	}

}
