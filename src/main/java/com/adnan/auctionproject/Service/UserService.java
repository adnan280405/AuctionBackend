package com.adnan.auctionproject.Service;

import com.adnan.auctionproject.DTOs.UserRequest;
import com.adnan.auctionproject.Entity.Auction;
import com.adnan.auctionproject.Entity.Bid;
import com.adnan.auctionproject.Entity.Role;
import com.adnan.auctionproject.Entity.User;
import com.adnan.auctionproject.Repository.AuctionRepository;
import com.adnan.auctionproject.Repository.BidRepository;
import com.adnan.auctionproject.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AuctionRepository auctionRepository;
    private final BidRepository bidRepository;

    public User registration(UserRequest request){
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
                request.getPassword());

        user.setRole(Role.USER);


        return userRepository.save(user);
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
