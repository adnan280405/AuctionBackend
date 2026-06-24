package com.adnan.auctionproject.Controller;

import com.adnan.auctionproject.DTOs.BidRequest;
import com.adnan.auctionproject.DTOs.BidResponse;
import com.adnan.auctionproject.Entity.Bid;
import com.adnan.auctionproject.Service.BidService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bids")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class BidController {

    private final BidService bidService;

    @PostMapping
    public BidResponse placeBid(@RequestBody BidRequest request) {
        return bidService.placeBid(request);
    }

    @GetMapping("/auction/{auctionId}")
    public List<Bid> getAuctionBids(@PathVariable Long auctionId) {
        return bidService.getAuctionBids(auctionId);
    }
    @GetMapping("auction/{auctionId}//highest")
    public Double getHighestBid(@PathVariable Long auctionId){
        return bidService.getHighestBid(auctionId);
    }
}
