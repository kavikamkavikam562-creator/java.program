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
		    int a = sc.nextInt();
		    int ans = (a < 2) ? 0 : (a - 2) / 7 + 1;
		    System.out.println(ans);
		}

	}
}
