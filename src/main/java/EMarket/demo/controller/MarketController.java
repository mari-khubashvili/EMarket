package EMarket.demo.controller;


import EMarket.demo.entity.MarketItem;
import EMarket.demo.service.MarketService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
public class MarketController {

    @GetMapping("/market")
    public String marketPage() {
        return "index";
    }

    @GetMapping("/market/{id}")
    public String itemPage() {
        return "item";
    }
    @GetMapping("/market/add")
    public String addPage(){
        return "new-item";
    }
}
