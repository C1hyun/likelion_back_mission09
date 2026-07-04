package com.likelion.pbl.assignment.service;

import com.likelion.pbl.assignment.domain.Assignment;
import com.likelion.pbl.assignment.dto.*;
import com.likelion.pbl.assignment.repository.AssignmentRepository;
import com.likelion.pbl.member.domain.Member;
import com.likelion.pbl.member.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 클래스 레벨: @Transactional(readOnly = true)
 * 변경 메서드: @Transactional 개별 추가
 */
@Service
@Transactional(readOnly = true)
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final MemberRepository     memberRepository;

    public AssignmentService(AssignmentRepository assignmentRepository,
                             MemberRepository memberRepository) {
        this.assignmentRepository = assignmentRepository;
        this.memberRepository     = memberRepository;
    }

    // ── 과제 등록 ─────────────────────────────────────────────

    @Transactional
    public AssignmentResponse create(Long memberId, AssignmentCreateRequest req) {
        Member member = memberRepository.findById(memberId).orElse(null);
        if (member == null) return null;  // 멤버 없으면 null → Controller에서 404

        Assignment saved = assignmentRepository.save(
                new Assignment(req.getTitle(), req.getDescription(), member));
        return AssignmentResponse.from(saved);
    }

    // ── 멤버별 과제 목록 조회 ─────────────────────────────────

    public List<AssignmentResponse> findByMemberId(Long memberId) {
        return assignmentRepository.findByMemberId(memberId).stream()
                .map(AssignmentResponse::from)
                .toList();
    }

    // ── 단건 조회 ─────────────────────────────────────────────

    public AssignmentResponse findById(Long id) {
        return assignmentRepository.findById(id)
                .map(AssignmentResponse::from)
                .orElse(null);
    }

    // ── 수정 ─────────────────────────────────────────────────

    @Transactional
    public AssignmentResponse update(Long id, AssignmentUpdateRequest req) {
        Assignment assignment = assignmentRepository.findById(id).orElse(null);
        if (assignment == null) return null;

        assignment.updateInfo(req.getTitle(), req.getDescription());
        // @Transactional → dirty checking으로 UPDATE 자동 실행
        return AssignmentResponse.from(assignment);
    }

    // ── 삭제 ─────────────────────────────────────────────────

    @Transactional
    public boolean delete(Long id) {
        if (!assignmentRepository.existsById(id)) return false;
        assignmentRepository.deleteById(id);
        return true;
    }
}
