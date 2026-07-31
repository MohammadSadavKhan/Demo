package com.example.demo1.ZLogicalProgram;

//Insert comma in string
public class Test529 {

	public static void main(String[] args) {
		
		String name = "MohammadSadav";
		int index = 8;
		
		String result = name.substring(0, index) +" , "+name.substring(index);
		
		System.out.println(result);
		
		StringBuffer sb = new StringBuffer(name);
		
		sb.insert(index, " , ");
		
		System.out.println(sb);
	}
}