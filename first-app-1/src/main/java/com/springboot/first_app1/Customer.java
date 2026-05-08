package com.springboot.first_app1;


public class Customer {
	
	private int cid;
	private String cname;
	private int cyob;
	private String cemail;
	public Customer(int cid,String cname,int cyob,String cemail) {
		super();
		this.cid=cid;
		this.cname=cname;
		this.cyob=cyob;
		this.cemail=cemail;
	}
	public Customer(int cid,String cname,int cyob) {
		super();
		this.cid=cid;
		this.cname=cname;
		this.cyob=cyob;
	}
	public Customer(int cid,String cname) {
		super();
		this.cid=cid;
		this.cname=cname;
		
	}
	public Customer(int cid) {
		super();
		this.cid=cid;
		
	}
	
	
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public int getCyob() {
		if(cyob==0)
			return 0;
		else
		return 2026- cyob;
	}
	public void setCyob(int cyob) {
		this.cyob = cyob;
	}
	public String getCemail() {
	    if(cemail==null)
	    return null;
		else if (cemail.contains("@gmail.com"))
		return cemail;
		else if(cemail.contains("@yahoo.com"))
		return cemail; 
		else
	    return cemail+"@gmail.com"; 
	}
	public void setCemail(String cemail) {
		
		this.cemail = cemail;
		
	}
	
	

}
