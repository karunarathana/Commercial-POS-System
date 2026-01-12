package com.mmobile.pos.controller;

import com.mmobile.pos.constant.APIConstant;
import com.mmobile.pos.dto.UserDto;
import com.mmobile.pos.response.user_response.BaseLoginResponse;
import com.mmobile.pos.response.user_response.BaseRegisterUserResponse;
import com.mmobile.pos.response.user_response.BaseUserResponse;
import com.mmobile.pos.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping(APIConstant.API_ROOT)
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping(value = APIConstant.REGISTER_USER, method = RequestMethod.POST)
    public ResponseEntity<BaseRegisterUserResponse> registerUser(@Valid @RequestBody UserDto userDto) {
        logger.info("Request Started IN registerUser |Request={} |UserEmail={}", userDto,userDto.getUserEmail());
        BaseRegisterUserResponse response = userService.registerUser(userDto);
        logger.info("Request Completed IN registerUser |Response={}", response);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @RequestMapping(value = APIConstant.LOGIN_USER, method = RequestMethod.GET)
    public ResponseEntity<BaseLoginResponse> loginUser(@Valid @RequestParam("userEmail") String userEmail,
                                                       @RequestParam("password") String password) {
        logger.info("Request Started IN loginUser |UserEmail={}",userEmail);
        BaseLoginResponse response = userService.loginUser(userEmail,password);
        logger.info("Request Completed IN loginUser |Response={}", response);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @RequestMapping(value = APIConstant.FORGOT_USER, method = RequestMethod.POST)
    public ResponseEntity<BaseUserResponse> updateUser(@Valid @RequestBody UserDto userDto,
                                                       @RequestParam("userId") int userId) {
        logger.info("Request Started IN updateUser |UserEmail={}",userDto.getUserEmail());
        BaseUserResponse baseUserResponse = userService.updateUserById(userDto, userId);
        logger.info("Request Completed IN updateUser |Response={}", baseUserResponse);
        return new ResponseEntity<>(baseUserResponse, HttpStatus.CREATED);
    }
    @RequestMapping(value = APIConstant.DELETE_BY_USER_ID, method = RequestMethod.DELETE)
    public ResponseEntity<BaseUserResponse> deleteUser(@Valid @RequestParam("userId") int userId) {
        logger.info("Request Started IN deleteUser |UserId={}",userId);
        BaseUserResponse baseUserResponse = userService.deleteUserById(userId);
        logger.info("Request Completed IN deleteUser |Response={}", baseUserResponse);
        return new ResponseEntity<>(baseUserResponse, HttpStatus.CREATED);
    }
}
