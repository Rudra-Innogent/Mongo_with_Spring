//package com.innogent.crudwithmongo.dao;
//
//import com.innogent.crudwithmongo.entity.User;
//import com.innogent.crudwithmongo.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.server.ResponseStatusException;
//
//import java.util.List;
//
//@Service
//@Transactional
//public class UserDao {
//    @Autowired
//    UserRepository userRepository;
//
//    public User createUser(User user ){
//        return userRepository.save(user);
//    }
//
//    public User deleteUser(User user){
//        userRepository.delete(user);
//        return user;
//    }
//    public User findUserById(String id){
//        return userRepository.findById(id)
//                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
//    }
//    public List<User> findAllUser(){
//        return userRepository.findAll();
//    }
//
//    public List<User> findUserByName(String name){
//        return userRepository.findAllByName(name);
//    }
//    public boolean existByNameAndCity(String name, String city){
//        return userRepository.existsByNameAndCity(name,city);
//    }
//    public List<User> getUserFromCity(String city){
//        return userRepository.findAllByCity(city);
//    }
//}
