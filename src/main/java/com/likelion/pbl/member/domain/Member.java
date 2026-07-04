package com.likelion.pbl.member.domain;

import com.likelion.pbl.assignment.domain.Assignment;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String major;
    private int    generation;
    private String part;

    @Enumerated(EnumType.STRING)
    private RoleType roleType;

    private String studentId;  // Lion 전용
    private String position;   // Staff 전용

    /**
     * [양방향 관계]
     * mappedBy = "member" → 연관관계의 주인은 Assignment.member 필드
     * Member 쪽은 읽기 전용. DB에는 assignment 테이블의 member_id 컬럼만 존재.
     */
    @OneToMany(mappedBy = "member")
    private List<Assignment> assignments = new ArrayList<>();

    protected Member() {}

    public Member(String name, String major, int generation, String part,
                  RoleType roleType, String studentId, String position) {
        this.name       = name;
        this.major      = major;
        this.generation = generation;
        this.part       = part;
        this.roleType   = roleType;
        this.studentId  = studentId;
        this.position   = position;
    }

    public Long           getId()          { return id; }
    public String         getName()        { return name; }
    public String         getMajor()       { return major; }
    public int            getGeneration()  { return generation; }
    public String         getPart()        { return part; }
    public RoleType       getRoleType()    { return roleType; }
    public String         getStudentId()   { return studentId; }
    public String         getPosition()    { return position; }
    public List<Assignment> getAssignments() { return assignments; }

    public void updateInfo(String major, int generation, String part) {
        this.major      = major;
        this.generation = generation;
        this.part       = part;
    }
    public void updateStudentId(String studentId) { this.studentId = studentId; }
    public void updatePosition(String position)   { this.position  = position; }
}
