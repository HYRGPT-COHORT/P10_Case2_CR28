package com.deloitte.Its.dto;
	
	public class RemoteUserDTO {
	  private Long userId;
	  private Integer role;
	
	  public Long getUserId() { return userId; }
	  public void setUserId(Long userId) { this.userId = userId; }
	
	  public Integer getRole() { return role; }
	  public void setRole(Integer role) { this.role = role; }
	}