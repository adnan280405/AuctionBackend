package com.adnan.auctionproject.Service;

import com.adnan.auctionproject.DTOs.User.UserRequest;
import com.adnan.auctionproject.Entity.Auction;
import com.adnan.auctionproject.Entity.Bid;
import com.adnan.auctionproject.Entity.Role;
import com.adnan.auctionproject.Entity.User;
import com.adnan.auctionproject.Repository.AuctionRepository;
import com.adnan.auctionproject.Repository.BidRepository;
import com.adnan.auctionproject.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AuctionRepository auctionRepository;
    private final BidRepository bidRepository;
    private final BCryptPasswordEncoder encoder= new BCryptPasswordEncoder(12);
    private final AuthenticationManager authenticationManager;

    public String registration(UserRequest request){
        if(userRepository.existsByEmail(
                request.getEmail())){

            throw new RuntimeException(
                    "Email already exists");
        }

        User user = new User();

        user.setUsername(
                request.getUsername());

        user.setEmail(
                request.getEmail());

        user.setPassword(
                encoder.encode(request.getPassword()));

        user.setRole(Role.USER);

        userRepository.save(user);
        return "User registered successfully";
    }


    public String getUser(Long userId){
        User user= userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("User not found"));
        return user.getUsername();
    }

    public List<Auction> findUserAuction(Long userId){
        User user= userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("User not found"));
        return auctionRepository.findBySellerId(userId);
    }


    public List<Bid> getUserBids(Long userId){
        User user= userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("User not found"));
        return bidRepository.findByBidderId(userId);
    }
}
