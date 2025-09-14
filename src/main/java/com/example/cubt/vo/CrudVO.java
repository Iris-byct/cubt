package com.example.cubt.vo;

import java.util.List;

public class CrudVO {
	private String method;
	private List<CrudVO> dataList;
	private String id;
	private String chName;
	private List<CrudVO> errorList;
	private String errorMessage;
	
	public String getMethod() {
		return method;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public List<CrudVO> getDataList() {
		return dataList;
	}
	public void setDataList(List<CrudVO> dataList) {
		this.dataList = dataList;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getChName() {
		return chName;
	}
	public void setChName(String chName) {
		this.chName = chName;
	}
	public List<CrudVO> getErrorList() {
		return errorList;
	}
	public void setErrorList(List<CrudVO> errorList) {
		this.errorList = errorList;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

}
