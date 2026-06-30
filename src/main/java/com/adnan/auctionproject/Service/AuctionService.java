package com.adnan.auctionproject.Service;

import com.adnan.auctionproject.DTOs.Auction.AuctionRequest;
import com.adnan.auctionproject.DTOs.Auction.AuctionResponse;
import com.adnan.auctionproject.DTOs.Auction.UpdateAuctionRequest;
import com.adnan.auctionproject.DTOs.User.WinnerResponse;
import com.adnan.auctionproject.Entity.Auction;
import com.adnan.auctionproject.Entity.AuctionStatus;
import com.adnan.auctionproject.Entity.Bid;
import com.adnan.auctionproject.Entity.User;
import com.adnan.auctionproject.Repository.AuctionRepository;
import com.adnan.auctionproject.Repository.BidRepository;
import com.adnan.auctionproject.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class AuctionService {

    private final AuctionRepository auctionRepository;
    private final UserRepository userRepository;
    private final BidRepository bidRepository;

    public AuctionResponse createAuction(AuctionRequest request) {

        User seller = userRepository.findById(request.getSellerId())
                .orElseThrow(() -> new RuntimeException("Seller not found"));

        Auction auction = new Auction();

        auction.setTitle(request.getTitle());
        auction.setDescription(request.getDescription());
        auction.setStartingPrice(request.getStartingPrice());
        auction.setCurrentPrice(request.getStartingPrice());
        auction.setStartTime(request.getStartTime());
        auction.setEndTime(request.getEndTime());
        auction.setStatus(AuctionStatus.UPCOMING);
        auction.setSeller(seller);

        Auction savedAuction = auctionRepository.save(auction);

        return new AuctionResponse(
                savedAuction.getId(),
                savedAuction.getTitle(),
                savedAuction.getDescription(),
                savedAuction.getCurrentPrice(),
                savedAuction.getStatus()
        );
    }

    public List<AuctionResponse> getAllAuctions() {

        return auctionRepository.findAll()
                .stream()
                .map(auction -> new AuctionResponse(
                        auction.getId(),
                        auction.getTitle(),
                        auction.getDescription(),
                        auction.getCurrentPrice(),
                        auction.getStatus()
                ))
                .toList();
    }

    public AuctionResponse getAuctionById(Long auctionId) {

        Auction auction = auctionRepository.findById(auctionId)
                .orElseThrow(() -> new RuntimeException("Auction not found"));

        return new AuctionResponse(
                auction.getId(),
                auction.getTitle(),
                auction.getDescription(),
                auction.getCurrentPrice(),
                auction.getStatus()
        );
    }

    public AuctionResponse updateAuction(
            Long auctionId,
            Long userId,
            UpdateAuctionRequest request) {

        Auction auction = auctionRepository.findById(auctionId)
                .orElseThrow(() ->
                        new RuntimeException("Auction not found"));

        if (!auction.getSeller().getId().equals(userId)) {
            throw new RuntimeException(
                    "You can only update your own auctions");
        }

        if (auction.getStatus() != AuctionStatus.UPCOMING) {
            throw new RuntimeException(
                    "Only upcoming auctions can be updated");
        }

        List<Bid> bids = bidRepository.findByAuctionId(auctionId);

        if (!bids.isEmpty()) {
            throw new RuntimeException(
                    "Auction with bids cannot be updated");
        }

        auction.setTitle(request.getTitle());
        auction.setDescription(request.getDescription());
        auction.setStartingPrice(request.getStartingPrice());
        auction.setCurrentPrice(request.getStartingPrice());
        auction.setEndTime(request.getEndTime());

        Auction updatedAuction =
                auctionRepository.save(auction);

        return new AuctionResponse(
                updatedAuction.getId(),
                updatedAuction.getTitle(),
                updatedAuction.getDescription(),
                updatedAuction.getCurrentPrice(),
                updatedAuction.getStatus()
        );
    }
    public void deleteAuction(Long auctionId, Long userId) {

        Auction auction = auctionRepository.findById(auctionId)
                .orElseThrow(() ->
                        new RuntimeException("Auction not found"));

        if (!auction.getSeller().getId().equals(userId)) {
            throw new RuntimeException(
                    "You can only delete your own auctions");
        }
        List<Bid> bids = bidRepository.findByAuctionId(auctionId);

        if (!bids.isEmpty()) {
            throw new RuntimeException(
                    "Cannot delete auction with existing bids");
        }
        auctionRepository.delete(auction);
    }
    public WinnerResponse determineWinner(Long auctionId){
       Auction auction= auctionRepository.findById(auctionId)
               .orElseThrow(()-> new RuntimeException("Auction does not exist"));
       if(auction.getStatus()!=AuctionStatus.ENDED){
           throw new RuntimeException("Auction has not ended yet");
       }
        Bid winningBid = bidRepository
                .findTopByAuctionIdOrderByAmountDesc(auctionId)
                .orElseThrow(() ->
                        new RuntimeException("No bids placed"));

        return new WinnerResponse(
                winningBid.getBidder().getUsername(),
                winningBid.getAmount()
        );
    }

}


