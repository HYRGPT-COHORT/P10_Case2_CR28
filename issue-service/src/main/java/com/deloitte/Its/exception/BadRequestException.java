package com.deloitte.Its.exception;

public class BadRequestException extends RuntimeException {
  public BadRequestException(String message) { super(message); }
}