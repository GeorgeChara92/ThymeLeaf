package com.example.SnookerPlayers;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;

@Entity
@JsonPropertyOrder({ "id", "fname", "sname", "highestBreak", "matchEarnings" })
public class Players {

    @Id()
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String fname;
    @Column
    private String sname;
    @Column (name = "")
    private long matchEarnings;
    @Column
    private int highestBreak;

    @Column
    private int currentRanking;

    public Players() {
    }

    public Players(String fname, String sname, long matchEarnings, int highestBreak, int currentRanking) {
        this.fname = fname;
        this.sname = sname;
        this.matchEarnings = matchEarnings;
        this.highestBreak = highestBreak;
        this.currentRanking = currentRanking;
    }

    public Players(int id, String fname, String sname, long matchEarnings, int highestBreak, int currentRanking) {
        this.id = id;
        this.fname = fname;
        this.sname = sname;
        this.matchEarnings = matchEarnings;
        this.highestBreak = highestBreak;
        this.currentRanking = currentRanking;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public long getMatchEarnings() {
        return matchEarnings;
    }

    public void setMatchEarnings(long matchEarnings) {
        this.matchEarnings = matchEarnings;
    }

    public int getHighestBreak() {
        return highestBreak;
    }

    public void setHighestBreak(int highestBreak) {
        this.highestBreak = highestBreak;
    }

    public int getCurrentRanking() {
        return currentRanking;
    }

    public void setCurrentRanking(int currentRanking) {
        this.currentRanking = currentRanking;
    }

    @Override
    public String toString() {
        return "Players{" +
                "id=" + id +
                ", fname='" + fname + '\'' +
                ", sname='" + sname + '\'' +
                ", matchEarnings=" + matchEarnings +
                ", highestBreak=" + highestBreak +
                ", currentRanking=" + currentRanking +
                '}';
    }
}
