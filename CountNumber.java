package assignment261225;

public class CountNumber {

	public static void main(String[] args) {
		
		int num= 45678;
		
		int count=0;
		
		while(num>0)
		{
			
			//count++;
			
			num=num/10;
			
			count++;
		}
		System.out.println(count);
	}

}
