package com.example.demo;

import java.time.LocalDateTime;


public class ResponseStructure<T> {

	
	private int statescode;
	private String massage;
	private LocalDateTime localdatetime;
	private T data;
	public int getStatescode() {
		return statescode;
	}
	public void setStatescode(int statescode) {
		this.statescode = statescode;
	}
	public String getMassage() {
		return massage;
	}
	public void setMassage(String massage) {
		this.massage = massage;
	}
	public LocalDateTime getLocaldatetime() {
		return localdatetime;
	}
	public void setLocaldatetime(LocalDateTime localdatetime) {
		this.localdatetime = localdatetime;
	}
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
	@Override
	public String toString() {
		return "ResponseStructure [statescode=" + statescode + ", massage=" + massage + ", localdatetime="
				+ localdatetime + ", data=" + data + "]";
	}
	
	
}
