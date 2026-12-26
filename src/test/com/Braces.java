package test.com;

import java.util.ArrayDeque;
import java.util.Deque;

public class Braces {

	public static void main(String[] args) {
String str="{[()}";
int count=0;
for(int i=0;i<str.length();i++) {
	char ch=str.charAt(i);
	if(ch=='{'|| ch=='['|| ch=='(') {
		count++;
	}if(ch=='}'|| ch==']'|| ch==')') {
		
		count--;
	}
}if(count==0) {
	
	System.out.println("all braces are closed properly");
}
else {
	System.out.println("all braces are not close properly");
}
	}

}
