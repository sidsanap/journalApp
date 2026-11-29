package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.Poll;
// import net.engineeringdigest.journalApp.utilis.PollEventProducer;
import net.engineeringdigest.journalApp.entity.Vote;
import net.engineeringdigest.journalApp.service.PollService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/polls")
public class PollController {

    private final PollService pollService;

//    @Autowired
//    private PollEventProducer pollEventProducer;

    public PollController(PollService pollService) {
        this.pollService = pollService;
    }

    @GetMapping
    public ResponseEntity<List<Poll>> getPoll() {
        // Authenticated endpoint - requires JWT token from /api/auth/login
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();

        List<Poll> polls = pollService.getPolls();
        if (polls == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(polls);
    }

    @PostMapping
    public ResponseEntity<Poll> createPoll(@RequestBody Poll poll) {
        // Authenticated endpoint - requires JWT token from /api/auth/login
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();

        Poll createdPoll = pollService.createPoll(poll);
        // pollEventProducer.sendPollCreated(createdPoll);

        return ResponseEntity.ok(createdPoll);
    }

    @PostMapping("/vote")
    public ResponseEntity<Vote> castVote(@RequestBody Vote vote) {
        // Authenticated endpoint - requires JWT token from /api/auth/login
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();

        Vote castedVote = pollService.castVote(vote);
        return ResponseEntity.ok(castedVote);
    }

    @GetMapping("/results")
    public ResponseEntity<List<Vote>> getVotesByPollId() {
        // Authenticated endpoint - requires JWT token from /api/auth/login
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();

        List<Vote> votes = pollService.getVotes();
        return ResponseEntity.ok(votes);
    }
}
