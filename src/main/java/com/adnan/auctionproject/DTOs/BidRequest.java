package com.adnan.auctionproject.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BidRequest{
        Long auctionId;
        Long bidderId;
        Double amount;
}
