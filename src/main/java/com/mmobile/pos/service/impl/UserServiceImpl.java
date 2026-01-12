package com.mmobile.pos.service.impl;

import com.mmobile.pos.dto.UserDto;
import com.mmobile.pos.model.UserModel;
import com.mmobile.pos.repo.UserRepo;
import com.mmobile.pos.response.user_response.BaseAllUserResponse;
import com.mmobile.pos.response.user_response.BaseLoginResponse;
import com.mmobile.pos.response.user_response.BaseRegisterUserResponse;
import com.mmobile.pos.response.user_response.BaseUserResponse;
import com.mmobile.pos.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserRepo userRepo;
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    public UserServiceImpl(BCryptPasswordEncoder bCryptPasswordEncoder, UserRepo userRepo) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userRepo = userRepo;
    }

    @Override
    public BaseRegisterUserResponse registerUser(UserDto userDto) {
        logger.info("Method Execution Started IN registerUser |UserDto={} |UserEmail={}", userDto,userDto.getUserEmail());

        try {
            //Check existing email
            UserModel userData = userRepo.existsByEmail(userDto.getUserEmail());
            if(userData == null){
                UserModel userModel = createUserModel(userDto);
                UserModel dbResponse = userRepo.save(userModel);
                return createSuccessResponse(dbResponse);
            }
            return createErrorUserResponse("User with this email already exists",HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            logger.error("Error creating user: {}", e.getMessage(), e);
            return createErrorUserResponse("Failed to create user: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public BaseLoginResponse loginUser(String userEmail, String password) {
        logger.info("Method Execution Start In loginUser |UserEmail={}",userEmail);
        BaseLoginResponse baseLoginResponse = new BaseLoginResponse();
        UserModel userData = userRepo.existsByEmail(userEmail);
        try {
            if (userData != null){
                if(bCryptPasswordEncoder.matches(password,userData.getPassword())){
                    baseLoginResponse.setStatusCode(String.valueOf(HttpStatus.OK.value()));
                    baseLoginResponse.setMsg("Login Successfully");
                    baseLoginResponse.setData(userData);
                    return baseLoginResponse;
                }
                baseLoginResponse.setStatusCode(String.valueOf(HttpStatus.BAD_REQUEST.value()));
                baseLoginResponse.setMsg("Password Mismatched");
                baseLoginResponse.setData(null);
                return baseLoginResponse;
            }
            baseLoginResponse.setStatusCode(String.valueOf(HttpStatus.BAD_REQUEST.value()));
            baseLoginResponse.setMsg("Incorrect userEmail "+userEmail);
            return baseLoginResponse;
        }catch (Exception e){
            logger.error("Error Login user: {}", e.getMessage(), e);
            return createErrorLoginResponse("Failed to create user: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public BaseAllUserResponse allUsers() {
        logger.info("Method Execution Start In allUsers");
        BaseAllUserResponse baseAllUserResponse = new BaseAllUserResponse();
        try {
            List<UserModel> allUserResponse = userRepo.findAll();
            if(allUserResponse.equals(null)){
                baseAllUserResponse.setMsg(String.valueOf(HttpStatus.BAD_REQUEST.value()));
                baseAllUserResponse.setMsg("No user data our system");
                baseAllUserResponse.setData(null);
                return baseAllUserResponse;
            }
            baseAllUserResponse.setMsg(String.valueOf(HttpStatus.OK.value()));
            baseAllUserResponse.setMsg("Operation Successfully");
            baseAllUserResponse.setData(allUserResponse);
            return baseAllUserResponse;
        } catch (Exception e) {
            logger.error("Error Login user: {}", e.getMessage(), e);
            baseAllUserResponse.setStatusCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()));
            baseAllUserResponse.setMsg("Failed to all user: " + e.getMessage());
            baseAllUserResponse.setData(null);
            return baseAllUserResponse;
        }
    }

    @Override
    public BaseUserResponse deleteUserById(int userId) {
        logger.info("Method Execution Start In deleteUserById |UserId={}",userId);
        BaseUserResponse baseAllUserResponse = new BaseUserResponse();
        try {
            userRepo.deleteById((long) userId);
            baseAllUserResponse.setMsg(String.valueOf(HttpStatus.OK.value()));
            baseAllUserResponse.setMsg("Operation Successfully");
            logger.info("Method Execution Completed In deleteUserById |UserId={}",userId);
            return baseAllUserResponse;
        } catch (Exception e) {
            logger.error("Error Login user: {}", e.getMessage(), e);
            baseAllUserResponse.setStatusCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()));
            baseAllUserResponse.setMsg("Failed to delete user: " + e.getMessage());
            return baseAllUserResponse;
        }
    }

    @Override
    public BaseUserResponse updateUserById(UserDto userDto,int userId) {
        logger.info("Method Execution Start In updateUserById |UserDto={} |UserId={} |UserEmail={}",userDto,userId,userDto.getUserEmail());
        BaseUserResponse baseAllUserResponse = new BaseUserResponse();
        try {
            UserModel updateUserResponse = userRepo.save(updateUserModel(userDto, userId));
            if(updateUserResponse == null){
                baseAllUserResponse.setStatusCode(String.valueOf(HttpStatus.BAD_REQUEST.value()));
                baseAllUserResponse.setMsg("Operation Successfully");
                logger.info("Method Execution Completed In updateUserById |UserId={}",userId);
                return baseAllUserResponse;
            }
            baseAllUserResponse.setStatusCode(String.valueOf(HttpStatus.OK.value()));
            baseAllUserResponse.setMsg("Operation Successfully");
            return baseAllUserResponse;
        } catch (Exception e) {
            logger.error("Error Login user: {}", e.getMessage(), e);
            baseAllUserResponse.setStatusCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()));
            baseAllUserResponse.setMsg("Failed to delete user: " + e.getMessage());
            return baseAllUserResponse;
        }
    }

    public UserModel createUserModel(UserDto userDto){
        logger.info("Method Execution Start In createUserModel |Data={}",userDto);
        UserModel userModel = new UserModel();
        userModel.setUserEmail(userDto.getUserEmail());
        userModel.setPassword(bCryptPasswordEncoder.encode(userDto.getPassword()));
        userModel.setRegisteredAt(LocalDateTime.now());
        userModel.setRole(userDto.getRole());
        logger.info("Method Execution Completed In createUserModel |Data={}",userModel);
        return userModel;
    }
    public UserModel updateUserModel(UserDto userDto,int userId){
        logger.info("Method Execution Start In updateUserModel |Data={} |UserId={}",userDto,userId);
        UserModel userModel = new UserModel();
        userModel.setUserID((long) userId);
        userModel.setUserEmail(userDto.getUserEmail());
        userModel.setPassword(bCryptPasswordEncoder.encode(userDto.getPassword()));
        userModel.setRegisteredAt(LocalDateTime.now());
        userModel.setRole(userDto.getRole());
        logger.info("Method Execution Completed In updateUserModel |Data={}",userModel);
        return userModel;
    }
    private BaseRegisterUserResponse createSuccessResponse(UserModel user) {
        BaseRegisterUserResponse response = new BaseRegisterUserResponse();
        response.setStatusCode(String.valueOf(HttpStatus.CREATED.value()));
        response.setMsg("User created successfully");
        response.setData(user);
        return response;
    }
    private BaseRegisterUserResponse createErrorUserResponse(String message, HttpStatus status) {
        BaseRegisterUserResponse response = new BaseRegisterUserResponse();
        response.setMsg(String.valueOf(status.value()));
        response.setMsg(message);
        response.setData(null);
        return response;
    }
    private BaseLoginResponse createErrorLoginResponse(String message, HttpStatus status) {
        BaseLoginResponse response = new BaseLoginResponse();
        response.setMsg(String.valueOf(status.value()));
        response.setMsg(message);
        response.setData(null);
        return response;
    }
}
