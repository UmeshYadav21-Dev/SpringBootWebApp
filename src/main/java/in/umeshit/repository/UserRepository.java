package in.umeshit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.umeshit.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	
	public User  findByEmail(String email);
	

}
