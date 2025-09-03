//// src/main/java/com/example/cms/config/DataInitializer.java
//package com.example.cms.config;
//
//import com.example.cms.model.Role;
//import com.example.cms.repository.RoleRepository;
//import jakarta.annotation.PostConstruct;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//@Component
//public class DataInitializer {
//
//    @Autowired
//    private RoleRepository roleRepository;
//
//    @PostConstruct
//    public void init() {
//        addRoleIfMissing("ADMIN");
//        addRoleIfMissing("STUDENT");
//    }
//
//    private void addRoleIfMissing(String name) {
//        if (roleRepository.findByName(name).isEmpty()) {
//            roleRepository.save(new Role(null, name));
//        }
//    }
//}


// src/main/java/com/example/cms/config/DataInitializer.java
package com.example.cms.config;

import com.example.cms.model.Role;
import com.example.cms.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer {
    private final RoleRepository roleRepo;

    @PostConstruct
    public void initRoles() {
        if (roleRepo.count() == 0) {
            roleRepo.save(new Role(null, "ADMIN"));
            roleRepo.save(new Role(null, "STUDENT"));
        }
    }
}
