package day1;

public class program5_Typecasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Downcasting
		long num= (long) 543.443;
		int num1=(int)num;
		System.out.println(num1);
		
		float length=484.22f;
		int num2= (int)length;
		System.out.println(num2);
	
		double height= 332.3324;
		float num3= (float) height;
		System.out.println(num3);
		
		//upcasting
		
		int num4=8708;
		long lower= (long)num4;
		System.out.println(lower);
		
		int num5=(int)990.883;
		float lower1= (float) num5;
		System.out.println(lower1);
		
		float num6= (float) 983.234434;
		double lower2= (double)num6;
		System.out.println(lower2);
		
	}

}
