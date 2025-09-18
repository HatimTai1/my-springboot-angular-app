package com.acxtech.demoproject.controller;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.acxtech.demoproject.entity.UserDetails;
import com.acxtech.demoproject.service.UserDetailsService;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class UserDetailsController {
	
	 @Autowired
	 private UserDetailsService userDetailsService;

	
	 @PostMapping("/users")
	    public UserDetails saveUser(@RequestPart("userDetail") String userDetailJson,
	                               @RequestPart("file") MultipartFile file) throws IOException {
		 	ObjectMapper mapper = new ObjectMapper();
		    UserDetails userDetail = mapper.readValue(userDetailJson, UserDetails.class);
	        return userDetailsService.saveUserDetail(userDetail, file);
	    }
	 
	 @GetMapping("/users")
	    public List<UserDetails> getAllUsers() {
	        return userDetailsService.getAllUsers();
	    }
	 
	 @GetMapping("/users/export")
	    public ResponseEntity<byte[]> exportToExcel() throws IOException {
	        List<UserDetails> users = userDetailsService.getAllUsers();
	        Workbook workbook = new XSSFWorkbook();
	        Sheet sheet = workbook.createSheet("Users");

	        Row header = sheet.createRow(0);
	        header.createCell(0).setCellValue("Username");
	        header.createCell(1).setCellValue("Mobile No");
	        header.createCell(2).setCellValue("Address");
	        header.createCell(3).setCellValue("Skills");
	        header.createCell(4).setCellValue("Hobbies");
	        header.createCell(5).setCellValue("Photo File Name");

	        int rowCount = 1;
	        for (UserDetails u : users) {
	            Row row = sheet.createRow(rowCount++);
	            row.createCell(0).setCellValue(u.getUsername());
	            row.createCell(1).setCellValue(u.getMobileNo());
	            row.createCell(2).setCellValue(u.getAddress());
	            row.createCell(3).setCellValue(u.getSkills());
	            row.createCell(4).setCellValue(u.getHobbies());
	            row.createCell(5).setCellValue(u.getPhotoFileName());
	        }

	        ByteArrayOutputStream bos = new ByteArrayOutputStream();
	        workbook.write(bos);
	        workbook.close();

	        HttpHeaders headers = new HttpHeaders();
	        headers.add("Content-Disposition", "attachment; filename=users.xlsx");

	        return ResponseEntity.ok()
	                .headers(headers)
	                .contentType(MediaType.APPLICATION_OCTET_STREAM)
	                .body(bos.toByteArray());
	    }

}
