package assignment261225;


//Input: 48291
//Given a positive integer number, replace the digit at every odd position (from right to left, position starts from 1) 
//with 0 and print the new number.
//output: 08090

public class ReplaceNumber {

	public static void main(String[] args) {
		
		int num=4829;
		
		
		int count =0;
		while(num>0)
		{
			
			num=num/10;
			
			count++;
		}
		
		System.out.println(count);
		
		for(int i=count; i>=1;i-- )
		{
			
			int p= count;
			
			if(p%2==0)
			{
				
				
				
			}
			
		}

	}

}
