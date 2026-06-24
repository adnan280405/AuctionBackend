package com.adnan.auctionproject.Repository;

import com.adnan.auctionproject.Entity.Auction;
import com.adnan.auctionproject.Entity.Bid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuctionRepository extends JpaRepository<Auction, Long> {
     List<Auction> findBySellerId(Long sellerId);
}