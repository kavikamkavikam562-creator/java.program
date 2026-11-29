import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		while(n-- > 0){
		    int x = sc.nextInt();
		    int y = sc.nextInt();
		    int a = sc.nextInt();
		    int b = sc.nextInt();
		    
		    int count = 0;
		    if(x != a && x != b){
		        count++;
		    }
		    if(y != a && y != b){
		        count++;
		    }
		    
		    System.out.println(count);
		    
		}
	}
}
