package com.cms.model;

public class Complaint {
	private int id;
    private String name;
    private String issue;

    public Complaint() {}

    public Complaint(String name, String issue) {
        this.name = name;
        this.issue = issue;
    }

    public int getId()
    { 
    	return id;
    	}
    public void setId(int id) {
    	this.id = id; 
    	}

    public String getName() { 
    	return name; 
    	}
    public void setName(String name) { 
    	this.name = name; 
    	}

    public String getIssue() {
    	return issue; 
    	}
    public void setIssue(String issue) { 
    	this.issue = issue; 
    	}


}
