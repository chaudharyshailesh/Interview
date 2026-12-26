package test.com;

public class PalidromTest {

	public static void main(String[] args) {
		String name="abcbaaba";
		
      int count = palidrom(name);
      System.out.println(" count: "+count);
      
      String max = maxPalidrom(name);
      System.out.println("max : "+max);
      
	}

	private static String maxPalidrom(String name) {
		int len = name.length();
		String max="";
		for(int i=0;i<len;i++) {
			for(int j=i+2;j<=len;j++) {
				String vale=name.substring(i, j);
				boolean flag=checkPalidrome(vale);
				if(flag) {
					if(vale.length()>max.length()) {
						max=vale;
					}
				}
			}
		}
		return max;
	}

	private static boolean checkPalidrome(String vale) {
		int len=vale.length();
		for(int i=0;i<len/2;i++) {
			if(vale.charAt(i)!=vale.charAt(len-1-i)) {
				return false;
			}
		}
		return true;
	}

	private static int palidrom(String name) {
		int len= name.length();
		int count=0;
		
		for(int i=0; i<len;i++) {
			for(int j=i+1;j<=len;j++) {
				String subValue=name.substring(i, j);
				String revers=new StringBuilder(subValue).reverse().toString();
				if(subValue.equals(revers)) {
					count++;
				}
			}
		}     
		return count;
	}

}
