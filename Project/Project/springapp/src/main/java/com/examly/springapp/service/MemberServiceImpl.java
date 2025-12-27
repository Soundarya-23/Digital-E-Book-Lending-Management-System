package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {

    private static List<Member> members = new ArrayList<>();
    private static long counter = 1;

    @Override
    public Member addMember(Member member) {
        member.setMemberId(counter++);
        members.add(member);
        return member;
    }

    @Override
    public List<Member> getAllMembers() {
        return members;
    }

    @Override
    public Member getMemberById(Long id) {
        for (Member m : members) {
            if (m.getMemberId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    @Override
    public Member updateMember(Long id, Member member) {
        Member existing = getMemberById(id);
        if (existing != null) {
            existing.setName(member.getName());
            existing.setPhone(member.getPhone());
            existing.setEmail(member.getEmail());
        }
        return existing;
    }
    @Override
public List<Member> getMembersByPhone(String phone) {
    List<Member> result = new ArrayList<>();
    for (Member m : members) {
        if (m.getPhone().equals(phone)) {
            result.add(m);
        }
    }
    return result;
}
@Override
public List<Member> getMembersByEmail(String email) {
    List<Member> result = new ArrayList<>();
    for (Member m : members) {
        if (m.getEmail().equals(email)) {
            result.add(m);
        }
    }
    return result;
}


}
