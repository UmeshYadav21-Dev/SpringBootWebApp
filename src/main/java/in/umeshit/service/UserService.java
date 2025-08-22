package in.umeshit.service;

import in.umeshit.entity.User;

public interface UserService {
	
	public boolean registerUser(User user);
	
	public User loginUser(String email, String password);
	

}
