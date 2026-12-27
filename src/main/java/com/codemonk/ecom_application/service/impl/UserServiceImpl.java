package com.codemonk.ecom_application.service.impl;

import com.codemonk.ecom_application.dto.AddressDTO;
import com.codemonk.ecom_application.dto.UserRequest;
import com.codemonk.ecom_application.dto.UserResponse;
import com.codemonk.ecom_application.model.Address;
import com.codemonk.ecom_application.model.User;
import com.codemonk.ecom_application.repository.UserRepository;
import com.codemonk.ecom_application.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

//    List<User> userList = new ArrayList<>();

    public List<UserResponse> fetchAllUser() {
        return userRepository.findAll().stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
//        return userList;
    }

    public void addUser(UserRequest userRequest) {
        User user = new User();
        updateUserFromUserRequest(user, userRequest);
        userRepository.save(user);
//        userList.add(user);
//        return user;
    }

    @Override
    public void addMultiUser(List<UserRequest> listUser) {

        List<User> users = listUser.stream()
                .map(userRequest -> {
                    User user = new User();
                    updateUserFromUserRequest(user, userRequest);
                    return user;
                })
                .toList();

        userRepository.saveAll(users);
    }


    public Optional<UserResponse> fetchUser(Long id) {

//        return userList.stream().filter(user -> user.getId().equals(id))
//                .findFirst();

        return userRepository.findById(id)
                .map(this::mapToUserResponse);
    }

    @Override
    public boolean updateUser(Long id, UserRequest updatedUser) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    updateUserFromUserRequest(existingUser, updatedUser);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }

    private void updateAddress(User user, AddressDTO incoming) {
        Address address = user.getAddress();
        if (address == null) {
            address = new Address();
            user.setAddress(address);
        }

        if (incoming.getStreet() != null) address.setStreet(incoming.getStreet());
        if (incoming.getCity() != null) address.setCity(incoming.getCity());
        if (incoming.getState() != null) address.setState(incoming.getState());
        if (incoming.getCountry() != null) address.setCountry(incoming.getCountry());
        if (incoming.getZip() != null) address.setZip(incoming.getZip());
    }

    @Override
    public String deleteUser(Long id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            userRepository.delete(user.get());
            return "User Deleted Sucsesfully";
        }

        return "User Not Found!";

//        boolean removed = userList.removeIf(
//                user -> user.getId().equals(id)
//        );
//
//        return removed
//                ? "User Deleted Successfully"
//                : "User Not Found!";
    }

    private void updateUserFromUserRequest(User user, UserRequest userRequest) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());

        AddressDTO incoming = userRequest.getAddress();
        if (incoming != null) {
            Address address = user.getAddress();
            if (address == null) {
                address = new Address();
                user.setAddress(address);
            }
            address.setStreet(incoming.getStreet());
            address.setCity(incoming.getCity());
            address.setState(incoming.getState());
            address.setCountry(incoming.getCountry());
            address.setZip(incoming.getZip());
        }
    }

    private UserResponse mapToUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(String.valueOf(user.getId()));
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());

        if (user.getAddress() != null) {
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setZip(user.getAddress().getZip());
            response.setAddress(addressDTO);
        }

        return response;
    }

}
