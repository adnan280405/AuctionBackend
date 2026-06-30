package com.adnan.auctionproject.Service;

import com.adnan.auctionproject.DTOs.auth.UserPrincipal;
import com.adnan.auctionproject.Entity.User;
import com.adnan.auctionproject.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       User user= userRepository.findByUsername(username);
       if(user==null){
           throw new UsernameNotFoundException("User not found");
       }
        return new UserPrincipal(user);
    }
}
