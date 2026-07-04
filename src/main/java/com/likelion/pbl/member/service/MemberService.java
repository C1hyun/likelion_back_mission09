package com.likelion.pbl.member.service;

import com.likelion.pbl.member.domain.Member;
import com.likelion.pbl.member.domain.RoleType;
import com.likelion.pbl.member.dto.*;
import com.likelion.pbl.member.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 클래스 레벨: @Transactional(readOnly = true)
 * → 모든 메서드가 기본적으로 읽기 전용 트랜잭션 (dirty checking 생략, 성능↑)
 *
 * 변경 메서드: @Transactional 개별 추가 → readOnly 해제
 */
@Service
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository repository;

    public MemberService(MemberRepository repository) {
        this.repository = repository;
    }

    // ── 생성 ─────────────────────────────────────────────────

    @Transactional
    public MemberResponse createLion(LionCreateRequest req) {
        if (repository.existsByName(req.getName())) return null;
        Member saved = repository.save(new Member(
                req.getName(), req.getMajor(), req.getGeneration(), req.getPart(),
                RoleType.LION, req.getStudentId(), null));
        return MemberResponse.from(saved);
    }

    @Transactional
    public MemberResponse createStaff(StaffCreateRequest req) {
        if (repository.existsByName(req.getName())) return null;
        Member saved = repository.save(new Member(
                req.getName(), req.getMajor(), req.getGeneration(), req.getPart(),
                RoleType.STAFF, null, req.getPosition()));
        return MemberResponse.from(saved);
    }

    // ── 조회 (readOnly = true 적용) ───────────────────────────

    public List<MemberResponse> findAll() {
        return repository.findAll().stream()
                .map(MemberResponse::from)
                .toList();
    }

    public MemberResponse findById(Long id) {
        return repository.findById(id)
                .map(MemberResponse::from)
                .orElse(null);
    }

    // ── 수정 ─────────────────────────────────────────────────

    @Transactional
    public MemberResponse updateLion(Long id, LionUpdateRequest req) {
        Member member = repository.findById(id).orElse(null);
        if (member == null) return null;
        member.updateInfo(req.getMajor(), req.getGeneration(), req.getPart());
        member.updateStudentId(req.getStudentId());
        return MemberResponse.from(member);
    }

    @Transactional
    public MemberResponse updateStaff(Long id, StaffUpdateRequest req) {
        Member member = repository.findById(id).orElse(null);
        if (member == null) return null;
        member.updateInfo(req.getMajor(), req.getGeneration(), req.getPart());
        member.updatePosition(req.getPosition());
        return MemberResponse.from(member);
    }

    // ── 삭제 ─────────────────────────────────────────────────

    @Transactional
    public boolean deleteMember(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}
