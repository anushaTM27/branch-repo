package com.example;

import com.example.entity.Profile;
import com.example.entity.User;
import com.example.repository.ProfileRepository;
import com.example.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest

class DemoCrudApplicationTests {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private ProfileRepository profileRepository;

	@Test
	void saveUser(){
		User user = new User();
		user.setName("mike");
		userRepository.save(user);

	}

	@Test
	void saveUserWithProfile() {
		Profile p = new Profile();
		p.setBio("First user Profile");

		User user = new User();
		user.setName("mike");
		user.setProfile(p);

		userRepository.save(user);
//
//		Profile p = new Profile();
//		p.setBio("FirstUser Profile");
//
//		User user = new User();
//		user.setName("mike");
//		user.setProfile(p);
//
//		userRepository.save(user);
	}

}
