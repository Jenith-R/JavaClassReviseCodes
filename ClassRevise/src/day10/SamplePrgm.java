package day10;

public class SamplePrgm {

	public static void main(String[] args) {
		
////	Printing the Sum of Numbers
		int sum=0;
	
		for(int i=1;i<=10;i++)
	{
		sum=sum+i;
		System.out.println(sum);
	}
	
////	Printing the Even Numbers for 50
			int count=0;
			for(int i=1;i<=50;i++)
		{
			if(i%2==0) 
			{
///			Counting the Number of Even Numbers					
				count++;
			}
			
		}
			System.out.println(count);
			
////			Printing the Odd Numbers 

			for(int i=1;i<=50;i++)
			{
				if(i%2==1) 
				{
					System.out.println(i);
				}
	
			}

	

	}

}
