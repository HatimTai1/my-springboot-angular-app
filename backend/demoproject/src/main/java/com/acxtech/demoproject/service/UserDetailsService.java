package com.acxtech.demoproject.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.acxtech.demoproject.entity.UserDetails;
import com.acxtech.demoproject.repository.UserDetailsRepository;

@Service
public class UserDetailsService {
	
	@Autowired
    private UserDetailsRepository repository;
	
	public UserDetails saveUserDetail(UserDetails userDetail, MultipartFile file) throws IOException {
        if (file != null && !file.isEmpty()) {
            userDetail.setPhoto(file.getBytes());
            userDetail.setPhotoFileName(file.getOriginalFilename());
        }
        return repository.save(userDetail);
    }
	
	public List<UserDetails> getAllUsers() {
        return repository.findAll();
    }
}
