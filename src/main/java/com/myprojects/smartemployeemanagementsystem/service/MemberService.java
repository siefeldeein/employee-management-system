package com.myprojects.smartemployeemanagementsystem.service;

import com.myprojects.smartemployeemanagementsystem.entity.Member;

import java.util.List;

public interface MemberService {

    List<Member> findAll();

    Member findByUserId(String userId);

    void save(Member member);

    void deleteByUserId(String userId);

    void update(Member member);
}
