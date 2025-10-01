//package com.example.DTO;
//
//import java.util.Date;
//
//public class JobPostDTO {
//
//    private Long id;
//    private String jobTitle;
//    private String jobType;
//    private String jobLocation;
//    private String jobDescription;
//    private String companyName;
//    private String postedByEmail;
//    private Date postedDate;
//
//    public JobPostDTO() {}
//
//    public JobPostDTO(Long id, String jobTitle, String jobDescription, String jobLocation,
//                      String jobType, String companyName, String postedByEmail, Date postedDate) {
//        this.id = id;
//        this.jobTitle = jobTitle;
//        this.jobType = jobType; 
//        this.jobDescription = jobDescription;  
//        this.jobLocation = jobLocation;
//        this.companyName = companyName;
//        this.postedByEmail = postedByEmail;
//        this.postedDate = postedDate;
//    }
//
//	public Long id() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	public String jobTitle() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	public String jobDescription() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	public String jobLocation() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	public String companyName() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	public String jobType() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	public String postedByEmail() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	
//}
package com.example.DTO;

import java.util.Date;

public class JobPostDTO {
	
	public Long id;
	public String jobTitle;
	public String jobType;
	public String jobLocation;
	public String jobDescription;
	public String companyName;
	public String postedByEmail;
	public Date postedDate;
	
	
	public JobPostDTO() {}
	public JobPostDTO(Long id,String jobTitle,String jobDescription,String JobLocation,String jobType,String companyName,String postedByEmail,Date postedDSate) {
		this.id=id;
		this.jobTitle=jobTitle;
		this.jobType=jobType;
		this.jobDescription=jobDescription;
		this.jobLocation=jobLocation;
		this.companyName=companyName;
		this.postedByEmail=postedByEmail;
		this.postedDate=postedDate;
	}

}