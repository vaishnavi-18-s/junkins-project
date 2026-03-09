package com.example;
import java.util.Scanner;

public class add {

	public static void main(String[] args) 
	{
		String str="hello";
	    String rstr="";
	    
	    for(int i=0;i<str.length();i++)
	    {
	    	rstr=str.charAt(i)+rstr;
	    }
	    System.out.println("reversed str is "+rstr);
	    
		
		

	}

}

