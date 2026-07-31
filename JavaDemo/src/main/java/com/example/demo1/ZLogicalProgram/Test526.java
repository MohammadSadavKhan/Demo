package com.example.demo1.ZLogicalProgram;

//input ="flames", output= "flmes" , "flme" , "fle" , "fl" , "l"
public class Test526 {

	public static void main(String[] args) {
		
		String s1 = "ram";
		String s2 = "ramesh";
		
		String s3 = s2.replaceFirst(s1, "");
		
		System.out.println("S3 : "+s3 + " , length : "+s3.length());
		
        String input = "flames";

        StringBuffer sb = new StringBuffer(input);
        
        int index = s3.length()-1;
        
        while(sb.chars().count() > 1) {
        	
        	if(sb.chars().count() > index) {
        		System.out.println(sb.deleteCharAt(index));
        	}
        	
        	if(sb.chars().count() > index+2) {
        		System.out.println(sb.deleteCharAt(index + 2));
        	}

        	if(sb.chars().count() == index) {
        		
        		sb.deleteCharAt(0);
        		
        		System.out.println(sb);
        	}
        }
    }
}