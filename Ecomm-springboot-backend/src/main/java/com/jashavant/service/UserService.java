package com.jashavant.service;

import com.jashavant.exception.UserException;
import com.jashavant.model.User;

public interface UserService {

	public User findUserProfileByJwt(String jwt) throws UserException;
	
	public User findUserByEmail(String email) throws UserException;


}
