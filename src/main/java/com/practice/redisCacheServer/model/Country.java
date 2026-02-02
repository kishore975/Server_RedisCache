package com.practice.redisCacheServer.model;

import java.io.Serializable;

import lombok.Data;

@Data
public class Country implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int cId;
	private String cName;
	private int cCode;
	
	public Country() {
	}

	public Country(int cId, String cName, int cCode) {
		super();
		this.cId = cId;
		this.cName = cName;
		this.cCode = cCode;
	}
	
	public int getCId() { return cId; }
	public void setCId(int cId) { this.cId = cId; }

	public String getCName() { return cName; }
	public void setCName(String cName) { this.cName = cName; }

	public int getCCode() { return cCode; }
	public void setCCode(int cCode) { this.cCode = cCode; }
	
	
}
