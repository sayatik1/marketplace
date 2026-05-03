package com.marketplace.service.impl;

import com.marketplace.dto.user.UserDto;
import com.marketplace.dto.user.UserPassword;
import com.marketplace.entity.Roles;
import com.marketplace.entity.User;
import com.marketplace.mapper.UserMapper;
import com.marketplace.repository.RolesRepository;
import com.marketplace.repository.UserRepository;
import com.marketplace.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final RolesRepository rolesRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;


    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           RolesRepository rolesRepository,
                           UserMapper userMapper) {
        this.rolesRepository = rolesRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;

    }


    //SECURITY
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email);


        if(user == null){
            throw new UsernameNotFoundException("User Not Found");
        }

        return user;
    }

    @Override
    public Boolean register(UserDto u){

        User checkUser = userRepository.findByEmail(u.getEmail());

        if(checkUser != null){
            throw new IllegalArgumentException("User already exists");
        }

        if(!Objects.equals(u.getPassword(), u.getRe_password())){
            throw new IllegalArgumentException("Passwords do not match");
        }

        List<Roles> roles = new ArrayList<>();
        Roles roles1 = rolesRepository.findByName("ROLE_USER");
        roles.add(roles1);

        User user = User
                .builder()
                .email(u.getEmail())
                .password(passwordEncoder.encode(u.getPassword()))
                .fullName(u.getFullName())
                .phone(u.getPhone())
                .roles(roles)
                .build();

        userRepository.save(user);

        return true;
    }


    @Override
    public Boolean updatePassword(UserPassword u) {

        User checkUser = userRepository.findByEmail(u.getEmail());

        if (checkUser == null) {
            throw new EntityNotFoundException("User not found");
        }

        if (passwordEncoder.matches(u.getOldPassword(), checkUser.getPassword())) {
            if (u.getNewPassword().equals(u.getRe_newPassword())) {
                checkUser.setPassword(passwordEncoder.encode(u.getNewPassword()));
                userRepository.save(checkUser);
                return true;
            }
            throw new IllegalArgumentException("Passwords do not match");
        }
        throw new IllegalArgumentException("Wrong password");
    }

    @Override
    public void becomeSeller(User currentUser) {
        Roles role = rolesRepository.findByName("ROLE_SELLER");

        for(Roles r : currentUser.getRoles()){
           if(r.getName().equals(role.getName())){
               throw new IllegalStateException("You are already a seller");
           }
        }

        currentUser.getRoles().add(role);
        userRepository.save(currentUser);

    }


    //CRUD
    @Override
    public UserDto addUser(UserDto userDto){
        User user = userMapper.toEntity(userDto);
        if(user==null){
            throw new IllegalArgumentException("User is null");
        }else{
            return userMapper.toDto(userRepository.save(user));
        }
    }

    @Override
    public UserDto getUser(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Not found user by id = " + id));

        return userMapper.toDto(user);
    }

    @Override
    public List<UserDto> getUsers(){
        return userMapper.toDtoList(userRepository.findAll());
    }

    @Override
    public UserDto updateUser(Long id, UserDto userDto){

        if(userDto == null){
            throw new IllegalArgumentException("User is null");
        }
        User checkUser = userMapper.toEntity(getUser(id));

        checkUser.setEmail(userDto.getEmail());
        checkUser.setFullName(userDto.getFullName());
        checkUser.setPhone(userDto.getPhone());
        return userMapper.toDto(userRepository.save(checkUser));

    }

    @Override
    public void deleteUser(Long id){
        User checkUser = userMapper.toEntity(getUser(id));
        userRepository.delete(checkUser);
    }
}
