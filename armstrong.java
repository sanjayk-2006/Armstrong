import java.io.*;

class armstrong{
	
	public static void main(String []args){
	
		for (int i=100;i<=999;i++){
			
			int num=i;
			int sum=0;
			
			while(num>0){
				int rem=num%10;
				sum=sum+(rem*rem*rem);
				num=num/10;
			}
			if(sum==i){
				System.out.println("the Armstrong number is :" + i);
			}
		}
	}
}
