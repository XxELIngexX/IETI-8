package org.adaschool.api.controller.user;


import org.adaschool.api.exception.UserNotFoundException;
import org.adaschool.api.repository.user.User;
import org.adaschool.api.service.user.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@RestController
@RequestMapping("/v1/users")
public class UsersController {

    @Autowired
    private UsersService usersService;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
       User ignore = usersService.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
    @GetMapping
    public void getAllUsers() {
        usersService.getAllUsers();
    }
    @GetMapping("/{id}")
    public User findById(@PathVariable String id) throws UserNotFoundException {

        return usersService.findById(id).orElseThrow( () -> new UserNotFoundException(id));
    }
    @PutMapping("/{id}")
    public void updateUser(@PathVariable String id, @RequestBody User user) {
        User currentUser = usersService.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        // copiamos los valores del nuevo user al existente
        currentUser.setName(user.getName());
        currentUser.setLastName(user.getLastName());
        currentUser.setEmail(user.getEmail());
        currentUser.setPhone(user.getPhone());

        usersService.save(currentUser);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id) {
        User currentUser = usersService.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        usersService.deleteById(currentUser.getId());
    }

}
