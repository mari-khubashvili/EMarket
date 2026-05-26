package EMarket.demo.repository;

import EMarket.demo.entity.MarketItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarketRepository extends JpaRepository<MarketItem, Long> {
}
