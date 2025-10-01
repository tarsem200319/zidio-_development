//package com.example.service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.DTO.ApplicationDTO;
//import com.example.entity.Application;
//
//import ch.qos.logback.core.status.Status;
//
//@Service
//public class ApplicationService<ApplicationRepository> {
//	
//	@Autowired
//	private ApplicationRepository applicationRepository;
//	
//	public ApplicationDTO apply(ApplicationDTO dto) {
//		Application app= new Application();
//		app.setId(dto.id);
//		app.setStudentId(dto.studentId);
//		app.setJobId(dto.jobId);
//		app.setResumeURL(dto.resumeURL);
//		app.setStatus(dto.status);
//		app.setAppliedDate(dto.appliedDate);
//		
//		Application saved = applicationRepository.save(app);
//		
//		return new ApplicationDTO();
//	}
//
//	public List<ApplicationDTO>getApplicationByStudentId(Long studentId){
//		return ((Object) applicationRepository).findByStudentId(studentId)
//				.stream().map(app-> new ApplicationDTO(app.getId(),app.getStudentId(),app.getJobId(),app.getResumeURL(),app.getStatus(),app.getAppliedDate()))
//		        .collect(Collectors.toList());
//	}
//	public List<ApplicationDTO>getApplicationByJobId(Long jobId){
//		return ((Object) applicationRepository).findByJobId(jobId)
//		.stream().map(app-> new ApplicationDTO(app.getId(),app.getStudentId(),app.getJobId(),app.getResumeURL(),app.getStatus(),app.getAppliedDate()))
//        .collect(Collectors.toList());
//	}
//	
//	public void updateStatus(Long id ,Status status) {
//		Application app = ((Object) applicationRepository).findById(id).orElseThrow(()-> new RuntimeException("pplication not found"));
//		app.setStatus(status);
//		((Object) applicationRepository).save(app);
//		
//	}
//}
