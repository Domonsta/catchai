package com.example.BaseballAI.domain;

import jakarta.persistence.*; // JPA 사용을 위해 import
import java.io.Serializable;


@Entity
@Table(name = "game_schedule") // 매핑될 테이블 이름 지정
public class GameScheduleItem implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "time")
    private String time;

    @Column(name = "home_team")
    private String home_team;

    @Column(name = "away_team")
    private String away_team;

    @Column(name = "stadium")
    private String stadium;

    @Column(name = "status")
    private String status;

    @Column(name = "home_score")
    private Integer home_score;     // null 가능

    @Column(name = "away_score")
    private Integer away_score;     // null 가능

    @Column(name = "home_pitcher")
    private String home_pitcher;    // null 가능

    @Column(name = "away_pitcher")
    private String away_pitcher;    // null 가능

    @Column(name = "winner")
    private String winner;         // null 가능

    public GameScheduleItem() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getHome_team() {
        return home_team;
    }

    public void setHome_team(String home_team) {
        this.home_team = home_team;
    }

    public String getAway_team() {
        return away_team;
    }

    public void setAway_team(String away_team) {
        this.away_team = away_team;
    }

    public String getStadium() {
        return stadium;
    }

    public void setStadium(String stadium) {
        this.stadium = stadium;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getHome_score() {
        return home_score;
    }

    public void setHome_score(Integer home_score) {
        this.home_score = home_score;
    }

    public Integer getAway_score() {
        return away_score;
    }

    public void setAway_score(Integer away_score) {
        this.away_score = away_score;
    }

    public String getHome_pitcher() {
        return home_pitcher;
    }

    public void setHome_pitcher(String home_pitcher) {
        this.home_pitcher = home_pitcher;
    }

    public String getAway_pitcher() {
        return away_pitcher;
    }

    public void setAway_pitcher(String away_pitcher) {
        this.away_pitcher = away_pitcher;
    }

    public String getWinner() {
        return winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }
}