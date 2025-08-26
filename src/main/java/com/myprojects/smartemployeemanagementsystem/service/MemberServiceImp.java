package com.myprojects.smartemployeemanagementsystem.service;

import com.myprojects.smartemployeemanagementsystem.entity.Member;
import com.myprojects.smartemployeemanagementsystem.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberServiceImp implements MemberService{

    private MemberRepository memberRepository;

    public MemberServiceImp(MemberRepository memberRepository){
        this.memberRepository=memberRepository;
    }

    @Override
    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    @Override
    public Member findByUserId(String userId) {
         Optional<Member> res = memberRepository.findById(userId);
         return res.orElse(null);
    }

    @Override
    public void save(Member member) {
        memberRepository.save(member);
    }

    @Override
    public void deleteByUserId(String userId) {
        memberRepository.deleteById(userId);
    }

    @Override
    public void update(Member member) {
        memberRepository.save(member);
    }
}
