package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.Poll;
import net.engineeringdigest.journalApp.entity.Vote;
import net.engineeringdigest.journalApp.service.PollService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/polls")
public class PollController {

    private final PollService pollService;

    public PollController(PollService pollService) {
        this.pollService = pollService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Poll> getPoll(@PathVariable String id) {
        Poll poll = pollService.getPollById(id);
        if (poll == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(poll);
    }

    @PostMapping
    public ResponseEntity<Poll> createPoll(@RequestBody Poll poll) {
        Poll createdPoll = pollService.createPoll(poll);
        return ResponseEntity.ok(createdPoll);
    }

    @PostMapping("/vote")
    public ResponseEntity<Vote> castVote(@RequestBody Vote vote) {
        Vote castedVote = pollService.castVote(vote);
        return ResponseEntity.ok(castedVote);
    }

    @GetMapping("/results/{pollId}")
    public ResponseEntity<List<Vote>> getVotesByPollId(@PathVariable String pollId) {
        List<Vote> votes = pollService.getVotesByPollId(pollId);
        return ResponseEntity.ok(votes);
    }
}
