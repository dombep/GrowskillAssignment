package assignment261225;

public class SumofDigits {

	public static void main(String[] args) {
		
		int sum=0; 
		int num=569;
		
		
     while(num>0)
			
		{
    	 int lastdigit=num%10; 
    	 
    	 
    	 sum=sum+lastdigit;
			
		    
		    num=num/10;
				
			
		}
		
		System.out.println(sum);

	}

}
