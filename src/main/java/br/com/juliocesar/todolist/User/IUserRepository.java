package br.com.juliocesar.todolist.User;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IUserRepository extends JpaRepository<UserModel, UUID>  {
    UserModel findByUsername(String username);
    
}
