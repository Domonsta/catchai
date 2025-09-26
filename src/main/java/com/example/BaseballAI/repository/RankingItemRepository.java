package com.example.BaseballAI.repository;

import com.example.BaseballAI.domain.RankingItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RankingItemRepository extends JpaRepository<RankingItem, Long> {

    List<RankingItem> findAllByOrderByRankAsc();
}