package com.example.BaseballAI.repository;

import com.example.BaseballAI.domain.GameScheduleItem;
import org.springframework.data.jpa.repository.JpaRepository; // JpaRepository로 변경
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameScheduleItemRepository extends JpaRepository<GameScheduleItem, Long> { // ID 타입을 Long으로 변경

    List<GameScheduleItem> findByTimeContaining(String date);
}
