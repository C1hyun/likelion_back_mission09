package com.likelion.pbl.assignment.controller;

import com.likelion.pbl.assignment.dto.*;
import com.likelion.pbl.assignment.service.AssignmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    // ── POST /members/{memberId}/assignments ──────────────────
    @PostMapping("/members/{memberId}/assignments")
    public ResponseEntity<AssignmentResponse> create(
            @PathVariable Long memberId,
            @RequestBody AssignmentCreateRequest req) {
        AssignmentResponse res = assignmentService.create(memberId, req);
        if (res == null) return ResponseEntity.notFound().build();
        return ResponseEntity.status(201).body(res);
    }

    // ── GET /members/{memberId}/assignments ───────────────────
    @GetMapping("/members/{memberId}/assignments")
    public ResponseEntity<List<AssignmentResponse>> getByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(assignmentService.findByMemberId(memberId));
    }

    // ── GET /assignments/{id} ─────────────────────────────────
    @GetMapping("/assignments/{id}")
    public ResponseEntity<AssignmentResponse> getOne(@PathVariable Long id) {
        AssignmentResponse res = assignmentService.findById(id);
        if (res == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(res);
    }

    // ── PUT /assignments/{id} ─────────────────────────────────
    @PutMapping("/assignments/{id}")
    public ResponseEntity<AssignmentResponse> update(
            @PathVariable Long id,
            @RequestBody AssignmentUpdateRequest req) {
        AssignmentResponse res = assignmentService.update(id, req);
        if (res == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(res);
    }

    // ── DELETE /assignments/{id} ──────────────────────────────
    @DeleteMapping("/assignments/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!assignmentService.delete(id)) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
