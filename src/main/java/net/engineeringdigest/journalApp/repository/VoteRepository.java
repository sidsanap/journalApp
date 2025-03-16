package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.Vote;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VoteRepository extends MongoRepository<Vote, String> {
    List<Vote> findByPollId(String pollId);
}