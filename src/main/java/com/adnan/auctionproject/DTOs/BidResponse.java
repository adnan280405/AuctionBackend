package com.adnan.auctionproject.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BidResponse{
        Long bidId;
        Double amount;
        String bidderName;
}
