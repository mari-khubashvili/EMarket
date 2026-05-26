package EMarket.demo.controller;

import EMarket.demo.entity.MarketItem;
import EMarket.demo.service.MarketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MarketRestContoller {
    private final MarketService marketService;


    public MarketRestContoller(MarketService marketService) {
        this.marketService = marketService;
    }

    @GetMapping("/market")
    public List<MarketItem> getItems(@RequestParam(defaultValue = "0") int page) {
        return marketService.getAllItems(page);
    }
    @GetMapping("market/{id}")
    public MarketItem getItem(@PathVariable Long id) {
        return marketService.getItemById(id);
    }
    @PostMapping("/market/add")
    public void addItem(@RequestBody MarketItem item) {
        marketService.save(item);
    }
}
