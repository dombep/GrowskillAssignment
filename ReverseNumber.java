package assignment261225;

public class ReverseNumber {

	public static void main(String[] args) {
		
		int num=12345;
		
		int reverse=0;
		
		
		while(num!=0)
		{
			int lastdigit=num%10;//5
			
			reverse=reverse*10+lastdigit;//
			
			num=num/10;//1234
			
		}
		
System.out.println(reverse);
		
		
		
	}

}
