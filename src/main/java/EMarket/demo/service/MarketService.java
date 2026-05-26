package EMarket.demo.service;


import EMarket.demo.dto.CreateItemRequest;
import EMarket.demo.entity.MarketItem;
import EMarket.demo.repository.MarketRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MarketService {
    private final MarketRepository marketRepository;

    public MarketService(MarketRepository marketRepository) {
        this.marketRepository = marketRepository;
    }

    public void save(MarketItem item) {
        item.setSubmissionTime(LocalDateTime.now());
        marketRepository.save(item);
    }

public List<MarketItem> getAllItems(int page) {

    Pageable pageable = PageRequest.of(page, 6);
    return marketRepository.findAll(pageable).getContent();
}

    public MarketItem getItemById(Long id) {
        return marketRepository.findById(id)
                .orElseThrow();
    }
}
