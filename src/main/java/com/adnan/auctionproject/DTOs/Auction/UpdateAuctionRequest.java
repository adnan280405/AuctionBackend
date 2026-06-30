package com.adnan.auctionproject.DTOs.Auction;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAuctionRequest {
    private String title;
    private String description;
    private Double startingPrice;
    private LocalDateTime endTime;
}
