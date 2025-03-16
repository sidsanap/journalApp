package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.Poll;
import net.engineeringdigest.journalApp.entity.Vote;
import net.engineeringdigest.journalApp.repository.PollRepository;
import net.engineeringdigest.journalApp.repository.VoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PollService {

    private final PollRepository pollRepository;
    private final VoteRepository voteRepository;

    public PollService(PollRepository pollRepository, VoteRepository voteRepository) {
        this.pollRepository = pollRepository;
        this.voteRepository = voteRepository;
    }

    public Poll getPollById(String id) {
        return pollRepository.findById(id).orElse(null);
    }

    public Poll createPoll(Poll poll) {
        return pollRepository.save(poll);
    }

    public Vote castVote(Vote vote) {
        return voteRepository.save(vote);
    }

    public List<Vote> getVotesByPollId(String pollId) {
        return voteRepository.findByPollId(pollId);
    }
}