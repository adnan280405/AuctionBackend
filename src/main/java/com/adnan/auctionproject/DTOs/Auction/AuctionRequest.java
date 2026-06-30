package com.adnan.auctionproject.DTOs.Auction;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuctionRequest {
    Long sellerId;
    String title;
    String description;
    Double startingPrice;
    LocalDateTime startTime;
    LocalDateTime endTime;

}


