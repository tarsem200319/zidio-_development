package com.example.service;
import java.io.IOException;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

@Service

public class FileUploadService<Cloudinary> {
	
	@Autowired
	private Cloudinary cloudinary;
	
	public String uploadFile(MultipartFile file){
		
		return null;
		
	}

}