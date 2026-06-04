package com.crm.baseClass;

public class Path {
	    private final String conPath = ".\\src\\test\\resources\\Configuration.properties";
	    public String getConPath() {
	        return this.conPath;
	    }
	    
	    private static final String dwsLogin = "C:\\selenium\\DwsLogin.xlsx";
	    public static String getDwsLogin() {
	        return dwsLogin;
	    }
	}


