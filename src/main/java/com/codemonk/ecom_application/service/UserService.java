package com.codemonk.ecom_application.service;

import com.codemonk.ecom_application.dto.UserRequest;
import com.codemonk.ecom_application.dto.UserResponse;
import com.codemonk.ecom_application.model.User;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface UserService {

     public List<UserResponse> fetchAllUser();

     public void addUser(UserRequest userRequest);

     public void addMultiUser(List<UserRequest> listUser);

     public Optional<UserResponse> fetchUser(Long id);

     public boolean updateUser(Long id, UserRequest updatedUser);

     public String deleteUser(Long id);
}
