package com.SupplyChainManagement.SupplyChainManagement.user.Repository;

import com.SupplyChainManagement.SupplyChainManagement.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepo extends JpaRepository<User, UUID> {

  Optional<User> findByEmail(String email);
    Optional<User> findByPhoneNo(String phoneNo);

    boolean existsByEmail(String email);
    boolean existsByPhoneNo(String phoneNo);
}
