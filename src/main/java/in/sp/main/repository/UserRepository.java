package in.sp.main.repository;

import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entities.Users;

public interface UserRepository  extends JpaRepository<Users , Integer>{
	
	Users findByEmail(String email);

	
}
