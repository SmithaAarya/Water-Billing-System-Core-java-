package com.reva.water.util;

public class InvalidInputException extends Exception {
	private String msg=null;
	public InvalidInputException(String msg)
	{
		this.msg=msg;
	}
    @Override
    public String toString() {
        return msg;
    }
}