package com.myprojects.smartemployeemanagementsystem.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myprojects.smartemployeemanagementsystem.entity.Member;
import com.myprojects.smartemployeemanagementsystem.service.MemberService;

@RestController
@RequestMapping("/api")
public class MemberRestController {

    private MemberService memberService;

    @Autowired
    public MemberRestController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/members")
    public List<Member> findAll() {
        return memberService.findAll();
    }

    @GetMapping("/members/{userId}")
    public Member findByUserId(@PathVariable String userId) {
        Member member = memberService.findByUserId(userId);
        if (member == null) {
            throw new RuntimeException("Member not found with userId - " + userId);
        }
        return member;
    }

    @PostMapping("/members")
    public void add(@RequestBody Member member) {
        memberService.save(member);
    }

    @PutMapping("/members")
    public void edit(@RequestBody Member member) {
        Member existingMember = memberService.findByUserId(member.getUserId());
        if (existingMember == null) {
            throw new RuntimeException("Member not found with userId - " + member.getUserId());
        }
        memberService.update(member);
    }

    @DeleteMapping("/members/{userId}")
    public void delete(@PathVariable String userId) {
        Member member = memberService.findByUserId(userId);
        if (member == null) {
            throw new RuntimeException("Member not found with userId - " + userId);
        }
        memberService.deleteByUserId(userId);
    }
}
