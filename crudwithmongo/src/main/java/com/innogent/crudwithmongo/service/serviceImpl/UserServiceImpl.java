//package com.innogent.crudwithmongo.service.serviceImpl;
//
//import com.innogent.crudwithmongo.dao.UserDao;
//import com.innogent.crudwithmongo.dto.request.UserRequestDto;
//import com.innogent.crudwithmongo.dto.response.UserResponseDto;
//import com.innogent.crudwithmongo.entity.User;
//import com.innogent.crudwithmongo.mapper.UserMapper;
//import com.innogent.crudwithmongo.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Service;
//import org.springframework.web.server.ResponseStatusException;
//
//import java.util.List;
//
//@Service
//public class UserServiceImpl implements UserService {
//
//    @Autowired
//    private UserDao userdao;
//
//    @Autowired
//    private UserMapper userMapper;
//
//    @Override
//    public UserResponseDto addUser(UserRequestDto userRequest) {
//           if(userdao.existByNameAndCity(userRequest.getName(),userRequest.getCity())){
//               throw new ResponseStatusException(HttpStatus.CONFLICT,"User already exists");
//           }
//    return userMapper.toDto(userdao.createUser(userMapper.toEntity(userRequest)));
//    }
//
//    @Override
//    public UserResponseDto updateUser(String id, UserRequestDto userRequest) {
//        User user=userdao.findUserById(id);
//        if(user!=null){
//                user.setCity(userRequest.getCity());
//                user.setName(userRequest.getName());
//
//                return userMapper.toDto(userdao.createUser(user));
//            }
//        else{
//        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"User can not be updated");}
//    }
//
//    @Override
//    public UserResponseDto deleteUser(String id, UserRequestDto userRequest) {
//        User user=userdao.findUserById(id);
//        if(user!=null && user.getCity().equals(userRequest.getCity()) && user.getName().equals(userRequest.getName())){
//                return userMapper.toDto(userdao.deleteUser(user));
//            }
//        else{
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"User can not be deleted");}
//    }
//
//    @Override
//    public UserResponseDto getUserById(String id) {
//        User user=userdao.findUserById(id);
//        if(user!=null){
//            return userMapper.toDto(user);
//        }
//        else{
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"User not found");}
//
//    }
//
//    @Override
//    public List<UserResponseDto> getAllUsers() {
//       return userdao.findAllUser().stream()
//               .map(user->userMapper.toDto(user)).toList();
//    }
//
//    @Override
//    public List<UserResponseDto> getAllByCity(String city) {
//        return userdao.getUserFromCity(city).stream()
//                .map(user->userMapper.toDto(user)).toList();
//    }
//
//    @Override
//    public List<UserResponseDto> getAllByName(String name) {
//        return userdao.findUserByName(name).stream()
//                .map(user->userMapper.toDto(user)).toList();
//    }
//
//    @Override
//    public boolean existByNameAndCity(String name, String city) {
//        return userdao.existByNameAndCity(name,city);
//    }
//}
