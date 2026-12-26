package test.com;

public class ReverseString {
public static void main(String[] args) {
	String s="Shailesh";
	int len=s.length();
	StringBuilder rev=new StringBuilder();
	for(int i=0; i<len;i++){
	rev.append(s.charAt(len-i-1));
	
	}
	System.out.println(rev.toString());
}
}
