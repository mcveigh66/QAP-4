package com.golfclub.api.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.golfclub.api.model.Member;
import com.golfclub.api.repository.MemberRepository;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member addMember(Member member) {
        return memberRepository.save(member);
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public List<Member> searchMembers(String name, String membershipType, String phoneNumber, LocalDate tournamentStartDate) {
        if (name != null && !name.isEmpty()) {
            return memberRepository.findByNameContainingIgnoreCase(name);
        }
        if (membershipType != null && !membershipType.isEmpty()) {
            return memberRepository.findByMembershipTypeIgnoreCase(membershipType);
        }
        if (phoneNumber != null && !phoneNumber.isEmpty()) {
            return memberRepository.findByPhoneNumberContaining(phoneNumber);
        }
        if (tournamentStartDate != null) {
            return memberRepository.findDistinctByTournaments_StartDate(tournamentStartDate);
        }
        return memberRepository.findAll();
    }
}