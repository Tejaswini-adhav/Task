package com.values;

public class DuplicateValues {

	
	public static void main(String[] args) {
		String str="LOLO";
		
		str=str.toUpperCase();
		char[] ch=str.toCharArray();
		for (int i=0;i<=ch.length-1;i++)
		{
			//System.out.println(ch[i]);
			 int count = 1;

	            if (ch[i] == '0') {
	                continue;
	            }

	            for (int j = i + 1; j < ch.length; j++) {

	                if (ch[i] == ch[j]) {
	                    count++;
	                    ch[j] = '0';
	                }
	            }

	            if (count > 1) {
	                System.out.println(ch[i] + " = " + count);
	            }
		}
				
		
	}
}
