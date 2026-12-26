package problem.com.dsa.knapsack;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class FindMaxProfitGivenCapacity {
	/**
	4 20
	10 2 1 3
	10 5 10 10
    **/
	public static void main(String args[]) throws Exception {
		// BufferedReader
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String name = br.readLine(); // Reading input from STDIN
		System.out.println("Hi, " + name + "."); // Writing output to STDOUT
		
		if(name==null || name.strip().isEmpty()) return;
		
		StringTokenizer st = new StringTokenizer(name);
		// n total object 
		int n = Integer.parseInt(st.nextToken());
		// capacity
		int capacity = Integer.parseInt(st.nextToken());
		st = new StringTokenizer(br.readLine());
		int [] vi = new int [n];
		for(int i = 0; i<n;i++) {
			vi[i]=Integer.parseInt(st.nextToken());
		}
		st = new StringTokenizer(br.readLine());
		int [] wi = new int [n];
		for(int i = 0; i<n;i++) {
			wi[i]=Integer.parseInt(st.nextToken());
		}
		
		int [] dp = new int[capacity+1];
		
		for(int i = 0; i<n;i++) {
			int v = vi[i];
			int w = wi[i];
			for(int cap = capacity; cap>=w;cap--) {
				int currentItem = dp[cap-w]+v;
				if(currentItem>dp[cap]) {
					dp[cap] = currentItem;
				}
			}
		}

		System.out.println(dp[capacity]);
	}
}
