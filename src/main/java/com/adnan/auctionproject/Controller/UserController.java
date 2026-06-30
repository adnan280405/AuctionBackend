package com.adnan.auctionproject.Controller;

import com.adnan.auctionproject.DTOs.User.UserRequest;
import com.adnan.auctionproject.Entity.Auction;
import com.adnan.auctionproject.Entity.Bid;
import com.adnan.auctionproject.Entity.User;
import com.adnan.auctionproject.Service.JwtService;
import com.adnan.auctionproject.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController()
@RequestMapping("/api/users")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/register")
    public String registerUser(@RequestBody UserRequest request){
        return userService.registration(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody UserRequest request){
        Authentication authentication= authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        if(authentication.isAuthenticated()){
            return jwtService.generateToken(request.getUsername());
        }
        return "Invalid username or password";
    }

    
    @GetMapping("/auction")
    public List<Auction> getUserAuctions(@RequestParam Long userId){
        return userService.findUserAuction(userId);
    }

    @GetMapping("/bids")
    public List<Bid> viewBids(@RequestParam Long userId){
        return userService.getUserBids(userId);
    }

    @GetMapping("/{userId}")
    public String getUser(@PathVariable Long userId){
        return userService.getUser(userId);
    }

}
