package com.example.BaseballAI.dto.Crawling;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class GameScheduleItemDTO {
    private String time;
    private String home_team;
    private String away_team;
    private String stadium;
    private String status;
    private Integer home_score;
    private Integer away_score;
    private String home_pitcher;
    private String away_pitcher;
    private String winner;
}