package revision_practice;

import java.util.Arrays;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Howmany_alphabets_in_agiven_string {
	static int count_of_alpha=0;
	static int count_of_digit=0;
	static int count_of_whitespace=0;

	public static void main(String[] args) 
	{
		String s1="November  25  2025";
		System.out.println(s1);
		char[]c1=s1.toCharArray();
		System.out.println(Arrays.toString(c1));
		for(int i=0;i<s1.length();i++)
		{
			boolean b1=Character.isAlphabetic(c1[i]);
			boolean b2=Character.isDigit(c1[i]);
			boolean b3=Character.isWhitespace(c1[i]);
			if(b1==true)
			{
				count_of_alpha++;
				
			}
			if(b2==true)
			{
				count_of_digit++;
				
			}
			if(b3==true)
			{
				count_of_whitespace++;
			}
			
		}
System.out.println("count of alphabet in given string is"+count_of_alpha);
System.out.println("count of digit in the given string is"+count_of_digit);
System.out.println("count of whitespace in given string is"+count_of_whitespace);
	}

}
