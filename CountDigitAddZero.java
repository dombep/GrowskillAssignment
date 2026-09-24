package assignment261225;

public class CountDigitAddZero {

	public static void main(String[] args) {
		
		int num=12;
		
		int count=0;
		
        int originalnum=num;
        
        int result=0;
        
        while(num>0)
        	
        {
        	count++;
        	
        	num=num/10;	
        	
        }
        
        if(count==1)
        {
        	
        	result=originalnum*10;
        }
        else if(count==2)
        {
        	result=originalnum*100;
        	
        }
        
        else 
        
        {
        	
        	result=originalnum;
        	
        }
        
        System.out.println(result);

	}

}
