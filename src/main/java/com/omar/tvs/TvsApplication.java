package com.omar.tvs;

import jakarta.annotation.PostConstruct;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
/*import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;*/

import com.omar.tvs.entities.Role;
import com.omar.tvs.entities.User;
import com.omar.tvs.entities.Tv;
import com.omar.tvs.service.TvService;

@SpringBootApplication
public class TvsApplication implements CommandLineRunner {

    private final TvService tvService;
    /*private final PasswordEncoder passwordEncoder;*/
    /*private final UserService userService;*/

    @Autowired
    public TvsApplication(TvService tvService
                          /*PasswordEncoder passwordEncoder,*/) {
        this.tvService = tvService;
      /*  this.passwordEncoder = passwordEncoder;*/
      /*  this.userService = userService;*/
    }
  
    public static void main(String[] args) {
        SpringApplication.run(TvsApplication.class, args);
    }

    @Override
    public void run(String... args) {
      /*  System.out.println("Password Encoded BCRYPT :******************** ");
        System.out.println(passwordEncoder.encode("123"));*/
    }

  /*  @PostConstruct
    public void initUsers() {
        // Add roles if not exist
        if (!userService.roleExists("ADMIN")) userService.addRole(new Role(null, "ADMIN"));
        if (!userService.roleExists("AGENT")) userService.addRole(new Role(null, "AGENT"));
        if (!userService.roleExists("USER")) userService.addRole(new Role(null, "USER"));

        // Add users if not exist (raw passwords will be encoded inside service)
        if (!userService.userExists("admin"))
            userService.saveUser(new User(null, "admin", "123", true, null));
        if (!userService.userExists("adem"))
            userService.saveUser(new User(null, "omar", "123", true, null));
        if (!userService.userExists("user1"))
            userService.saveUser(new User(null, "user1", "123", true, null));

        // Assign roles to users
        userService.addRoleToUser("admin", "ADMIN");
        userService.addRoleToUser("omar", "USER");
        userService.addRoleToUser("omar", "AGENT");
        userService.addRoleToUser("user1", "USER");
    }*/
}
