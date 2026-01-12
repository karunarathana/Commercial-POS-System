package com.mmobile.pos.service;

import com.mmobile.pos.dto.UserDto;
import com.mmobile.pos.response.user_response.BaseAllUserResponse;
import com.mmobile.pos.response.user_response.BaseLoginResponse;
import com.mmobile.pos.response.user_response.BaseRegisterUserResponse;
import com.mmobile.pos.response.user_response.BaseUserResponse;

public interface UserService {
    BaseRegisterUserResponse registerUser(UserDto userDto);
    BaseLoginResponse loginUser(String userEmail, String password);
    BaseAllUserResponse allUsers();
    BaseUserResponse deleteUserById(int userId);
    BaseUserResponse updateUserById(UserDto userDto,int userId);
}
