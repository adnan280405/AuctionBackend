package com.adnan.auctionproject.DTOs.Auction;

import com.adnan.auctionproject.Entity.AuctionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuctionResponse{
        Long id;
        String title;
        String description;
        Double currentPrice;
        AuctionStatus status;
 }

