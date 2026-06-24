package com.adnan.auctionproject.Service;

import com.adnan.auctionproject.DTOs.BidRequest;
import com.adnan.auctionproject.DTOs.BidResponse;
import com.adnan.auctionproject.Entity.Auction;
import com.adnan.auctionproject.Entity.AuctionStatus;
import com.adnan.auctionproject.Entity.Bid;
import com.adnan.auctionproject.Entity.User;
import com.adnan.auctionproject.Repository.AuctionRepository;
import com.adnan.auctionproject.Repository.BidRepository;
import com.adnan.auctionproject.Repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@AllArgsConstructor
public class BidService {

    private final BidRepository bidRepository;
    private final AuctionRepository auctionRepository;
    private final UserRepository userRepository;

    @Transactional
    public BidResponse placeBid(BidRequest request) {

        Auction auction = auctionRepository.findById(request.getAuctionId())
                .orElseThrow(() -> new RuntimeException("Auction not found"));

        User bidder = userRepository.findById(request.getBidderId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (auction.getStatus() != AuctionStatus.ACTIVE) {
            throw new RuntimeException("Auction is not active");
        }

        if (request.getAmount() <= auction.getCurrentPrice()) {
            throw new RuntimeException(
                    "Bid must be greater than current price"
            );
        }

        Bid bid = new Bid();

        bid.setAmount(request.getAmount());
        bid.setBidTime(LocalDateTime.now());
        bid.setAuction(auction);
        bid.setBidder(bidder);

        Bid savedBid = bidRepository.save(bid);

        auction.setCurrentPrice(request.getAmount());
        auctionRepository.save(auction);

        return new BidResponse(
                savedBid.getId(),
                savedBid.getAmount(),
                bidder.getUsername()
        );
    }



    public List<Bid> getAuctionBids(Long auctionId) {
        Auction auction = auctionRepository.findById(auctionId)
                .orElseThrow(() ->
                        new RuntimeException("Auction not found"));
        return bidRepository.findByAuctionId(auctionId);
    }



    public Double getHighestBid(Long auctionId){
        Bid bid = bidRepository
                .findTopByAuctionIdOrderByAmountDesc(auctionId)
                .orElseThrow(() ->
                        new RuntimeException("No bids found"));
        return bid.getAmount();
    }

}


