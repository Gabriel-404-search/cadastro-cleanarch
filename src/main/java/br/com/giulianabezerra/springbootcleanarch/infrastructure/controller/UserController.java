package br.com.giulianabezerra.springbootcleanarch.infrastructure.controller;

import br.com.giulianabezerra.springbootcleanarch.application.usecases.CreateUserInteractor;
import br.com.giulianabezerra.springbootcleanarch.domain.entity.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
public class UserController {
    private final CreateUserInteractor creatUserInterector;
    private final UserDTOMapper userDTOMapper;


    public UserController(CreateUserInteractor creatUserInterector, UserDTOMapper userDTOMapper) {
        this.creatUserInterector = creatUserInterector;
        this.userDTOMapper = userDTOMapper;
    }

    @PostMapping
    CreateUserResponse create(@RequestBody CreateUserRequest request){
        User userBusinessObj = userDTOMapper.toUser(request);
        User user = creatUserInterector.createUser(userBusinessObj);
        return userDTOMapper.toResponse(user);
    }
}
