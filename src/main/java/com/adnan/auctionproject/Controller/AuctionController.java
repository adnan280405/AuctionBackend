package com.adnan.auctionproject.Controller;

import com.adnan.auctionproject.DTOs.AuctionRequest;
import com.adnan.auctionproject.DTOs.AuctionResponse;
import com.adnan.auctionproject.DTOs.UpdateAuctionRequest;
import com.adnan.auctionproject.DTOs.WinnerResponse;
import com.adnan.auctionproject.Service.AuctionService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auctions")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AuctionController {

    private final AuctionService auctionService;

    @PostMapping
    public AuctionResponse createAuction(@RequestBody AuctionRequest request) {
        return auctionService.createAuction(request);
    }

    @GetMapping
    public List<AuctionResponse> getAllAuctions() {
        return auctionService.getAllAuctions();
    }

    @GetMapping("/{auctionId}")
    public AuctionResponse getAuctionById(@PathVariable Long auctionId) {
        return auctionService.getAuctionById(auctionId);
    }

    @PutMapping("/{auctionId}")
    public AuctionResponse updateAuction(
            @PathVariable Long auctionId,
            @RequestParam Long userId,
            @RequestBody UpdateAuctionRequest request) {

        return auctionService.updateAuction(
                        auctionId,
                        userId,
                        request);
    }
    @DeleteMapping("/{auctionId}")
    public String deleteAuction(
            @PathVariable Long auctionId,
            @RequestParam Long userId) {
        auctionService.deleteAuction(auctionId, userId);
        return "Deleted";
    }

    @GetMapping("/{auctionId}/winner")
    public WinnerResponse getWinner(@PathVariable Long auctionId){
        return auctionService.determineWinner(auctionId);
    }
}
