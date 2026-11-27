package com.golfclub.api.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.golfclub.api.model.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {

    List<Member> findByNameContainingIgnoreCase(String name);

    List<Member> findByMembershipTypeIgnoreCase(String membershipType);

    List<Member> findByPhoneNumberContaining(String phoneNumber);

    List<Member> findDistinctByTournaments_StartDate(LocalDate startDate);
}