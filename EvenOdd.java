package assignment261225;

public class EvenOdd {

	public static void main(String[] args) {


		int num=23456;
		
		int eventcount=0;
		
		int oddcount=0;
		
		while(num>0)
			
		{
			int lastdigit=num%10;
			
			if(lastdigit%2==0)
			{
				eventcount++;
				
			}
			
			else
			{
				oddcount++;
			}
			
			num=num/10;
			
		}
		
		System.out.println(eventcount);
		
		System.out.println(oddcount);

	}

}
