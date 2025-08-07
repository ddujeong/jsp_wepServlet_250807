package com.ddu.dto;

public class memberDto {
	private String memberId;
	private String memberName;
	private int memberAge;
	private String date;
	public memberDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public memberDto(String memberId, String memberName, int memberAge, String date) {
		super();
		this.memberId = memberId;
		this.memberName = memberName;
		this.memberAge = memberAge;
		this.date = date;
	}
	public String getMemberId() {
		return memberId;
	}
	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}
	public String getMemberName() {
		return memberName;
	}
	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
	public int getMemberAge() {
		return memberAge;
	}
	public void setMemberAge(int memberAge) {
		this.memberAge = memberAge;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
}
