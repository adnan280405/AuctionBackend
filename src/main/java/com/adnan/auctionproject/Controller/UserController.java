package com.adnan.auctionproject.Controller;

import com.adnan.auctionproject.DTOs.UserRequest;
import com.adnan.auctionproject.Entity.Auction;
import com.adnan.auctionproject.Entity.Bid;
import com.adnan.auctionproject.Entity.User;
import com.adnan.auctionproject.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/api/users")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody UserRequest request){
        return userService.registration(request);
    }

    @GetMapping("/auction")
    public List<Auction> getUserAuctions(@RequestBody Long userId){
        return userService.findUserAuction(userId);
    }

    @GetMapping("/bids")
    public List<Bid> viewBids(@RequestBody Long userId){
        return userService.getUserBids(userId);
    }

    @GetMapping
    public String getUser(@RequestBody Long userId){
        return userService.getUser(userId);
    }

}
