package com.pms.util;

import java.time.LocalDateTime;

public class ResponseStructure<T> {

	private int statuscode;
	private String message;
	private T data;
	private LocalDateTime localdatetime;
	public int getStatuscode() {
		return statuscode;
	}
	public void setStatuscode(int statuscode) {
		this.statuscode = statuscode;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
	public LocalDateTime getLocaldatetime() {
		return localdatetime;
	}
	public void setLocaldatetime(LocalDateTime localdatetime) {
		this.localdatetime = localdatetime;
	}
	@Override
	public String toString() {
		return "ResponseStructure [statuscode=" + statuscode + ", message=" + message + ", data=" + data
				+ ", localdatetime=" + localdatetime + "]";
	}
	
}
