//package com.innogent.crudwithmongo.controller;
//
//import com.innogent.crudwithmongo.dto.request.UserRequestDto;
//import com.innogent.crudwithmongo.dto.response.UserResponseDto;
//import com.innogent.crudwithmongo.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/users")
//public class UserController {
//
//    @Autowired
//    UserService userService;
//
//    @PostMapping("/create")
//    public ResponseEntity<UserResponseDto> createUser(@RequestBody UserRequestDto userRequest) {
//        UserResponseDto response=userService.addUser(userRequest);
//        return ResponseEntity.ok(response);
//    }
//
//    @PutMapping("/update/{id}")
//    public ResponseEntity<UserResponseDto> updateUser(@PathVariable String id, @RequestBody UserRequestDto userRequest) {
//        UserResponseDto response=userService.updateUser(id,userRequest);
//        return ResponseEntity.ok(response);
//    }
//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<UserResponseDto> deleteUser(@PathVariable String id, @RequestBody UserRequestDto userRequest) {
//        UserResponseDto response=userService.deleteUser(id,userRequest);
//        return ResponseEntity.ok(response);
//    }
//
//    @GetMapping("/getUser/{id}")
//    public ResponseEntity<UserResponseDto> getUserById(@PathVariable String id){
//        UserResponseDto response=userService.getUserById(id);
//        return ResponseEntity.ok(response);
//    }
//    @GetMapping("/getAllUsers")
//    public ResponseEntity<List<UserResponseDto>> getAllUser(){
//        List<UserResponseDto> users=userService.getAllUsers();
//        return ResponseEntity.ok(users);
//    }
//
//    @GetMapping("/getAllUsersByCity/{city}")
//    public ResponseEntity<List<UserResponseDto>> getAllUserByCity(@PathVariable String city){
//        List<UserResponseDto> users=userService.getAllByCity(city);
//        return ResponseEntity.ok(users);
//    }
//
//    @GetMapping("/getAllUsersByName/{name}")
//    public ResponseEntity<List<UserResponseDto>> getAllUserByName(@PathVariable String name){
//        List<UserResponseDto> users=userService.getAllByName(name);
//        return ResponseEntity.ok(users);
//    }
//}
