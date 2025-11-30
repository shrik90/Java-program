package com.nt.service;


public class ActorNotFoundException extends RuntimeException {

	public  ActorNotFoundException() {
		super();
		
	}
	
	public  ActorNotFoundException(String msg) {
		super(msg);
		
	}
}
