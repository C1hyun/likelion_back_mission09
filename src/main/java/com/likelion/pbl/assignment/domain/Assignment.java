package com.likelion.pbl.assignment.domain;

import com.likelion.pbl.member.domain.Member;
import jakarta.persistence.*;

/**
 * [Assignment 엔티티]
 * @ManyToOne  : 여러 과제가 하나의 멤버에 속함 (N쪽 = 연관관계 주인)
 * @JoinColumn : assignment 테이블에 member_id 외래 키 컬럼 생성
 */
@Entity
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    protected Assignment() {}

    public Assignment(String title, String description, Member member) {
        this.title       = title;
        this.description = description;
        this.member      = member;
    }

    public Long   getId()          { return id; }
    public String getTitle()       { return title; }
    public String getDescription() { return description; }
    public Member getMember()      { return member; }

    public void updateInfo(String title, String description) {
        this.title       = title;
        this.description = description;
    }
}
