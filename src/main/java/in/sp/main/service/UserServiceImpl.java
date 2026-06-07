package in.sp.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Users;
import in.sp.main.repository.UserRepository;
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;
	@Override
	public Users UserRegister(Users user) {
		
		return	userRepository.save(user);
		
		
		
	}
	
	public Users getUser(String email) {
		return userRepository.findByEmail(email);
		
	}
	
}
