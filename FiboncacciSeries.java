package assignment261225;

public class FiboncacciSeries {
	
	static void test(int num)
	{
         int a=0;
         int b=1;
         
         System.out.print(a +" "+b+" ");
         
        for(int i=1; i<=num; i++)
        {
        	int c= a+b;
        	a=b;
        	b=c;
        	
        	System.out.print(c+" ");
        }
		
	}

	public static void main(String[] args) {

        int num=10;
		test(num);

	}

}
