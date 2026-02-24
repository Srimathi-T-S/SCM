package com.SupplyChainManagement.SupplyChainManagement.security;

import com.SupplyChainManagement.SupplyChainManagement.user.Repository.UserRepo;
import com.SupplyChainManagement.SupplyChainManagement.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepo userRepository;

    /**
     * Used during login (email OR phone)
     */
    @Override
    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(identifier)
                .or(() -> userRepository.findByPhoneNo(identifier))
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return mapToUserDetails(user);
    }

    /**
     * Used by JWT filter (userId from token)
     */
    public UserDetails loadUserById(UUID userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return mapToUserDetails(user);
    }

    private UserDetails mapToUserDetails(User user) {

        return new org.springframework.security.core.userdetails.User(
                user.getEmail() != null ? user.getEmail() : user.getPhoneNo(),
                user.getPasswordHash(),   // IMPORTANT
                List.of(new SimpleGrantedAuthority( "ROLE_" + user.getRole().name()))
        );
    }
}
