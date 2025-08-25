package com.voting.votingapp.controllers;

import com.voting.votingapp.model.Poll;
import com.voting.votingapp.request.Vote;
import com.voting.votingapp.services.PollService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("/api/polls")
@CrossOrigin("http://localhost:4200")
@RestController
public class PollController {

    private PollService pollService;

    public PollController(PollService pollService){
        this.pollService = pollService;
    }

    @PostMapping
    public Poll createPoll(@RequestBody Poll poll){

        return  pollService.createPoll(poll);
    }
    @GetMapping
    public List<Poll> getAllPolls(){

        return pollService.getAllPolls() ;

    }
    @GetMapping("/{id}")
    public ResponseEntity<Poll> getAllPolls(@PathVariable Long id){

        return pollService.getPollById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }
    @PostMapping("/vote")
    public void vote(@RequestBody Vote vote)
    {
         pollService.vote(vote.getPollId(), vote.getOptionIndex());
    }


}
