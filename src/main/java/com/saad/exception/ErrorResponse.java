package com.saad.exception;

import java.time.LocalDateTime;

public class ErrorResponse 
{
	 private int status;

	 private String message;

	 private LocalDateTime timestamp;
	 
	 public ErrorResponse(int status, String message, LocalDateTime timeStamp)
	 {
		 this.status = status;
		 this.message = message;
		 this.timestamp = timeStamp;
	 }

	 public int getStatus() {
		 return status;
	 }

	 public String getMessage() {
		 return message;
	 }

	 public LocalDateTime getTimestamp() {
		 return timestamp;
	 }
}
