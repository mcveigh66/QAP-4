package com.golfclub.api.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.golfclub.api.model.Member;
import com.golfclub.api.model.Tournament;
import com.golfclub.api.repository.MemberRepository;
import com.golfclub.api.repository.TournamentRepository;

@Service
public class TournamentService {

    private final TournamentRepository tournamentRepository;
    private final MemberRepository memberRepository;

    public TournamentService(TournamentRepository tournamentRepository, MemberRepository memberRepository) {
        this.tournamentRepository = tournamentRepository;
        this.memberRepository = memberRepository;
    }

    public Tournament addTournament(Tournament tournament) {
        return tournamentRepository.save(tournament);
    }

    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    public Tournament registerMember(Long tournamentId, Long memberId) {
        Tournament tournament = tournamentRepository.findById(tournamentId).orElse(null);
        Member member = memberRepository.findById(memberId).orElse(null);

        if (tournament != null && member != null) {
            tournament.getParticipatingMembers().add(member);
            return tournamentRepository.save(tournament);
        }

        return null;
    }

    public List<Tournament> searchTournaments(LocalDate startDate, String location) {
        if (startDate != null) {
            return tournamentRepository.findByStartDate(startDate);
        }
        if (location != null && !location.isEmpty()) {
            return tournamentRepository.findByLocationContainingIgnoreCase(location);
        }
        return tournamentRepository.findAll();
    }
}