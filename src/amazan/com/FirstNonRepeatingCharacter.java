package amazan.com;

public class FirstNonRepeatingCharacter {

	public static void main(String[] args) {
		String s="aedshadfsfedggrhrhp";
		char c=firstNonRepeatedChar(s);
		System.out.println(c);
	}

	private static char firstNonRepeatedChar(String s) {
		
		for(int i=0;i<s.length();i++) {
			boolean repeated=false;
			for(int j=0;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j) && (i!=j)) {
					repeated=true;
					break;
				}
			}
			if(!repeated) {
				return s.charAt(i);
			}
		}

		return '-';
	}

}
