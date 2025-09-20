package edu.ijse.socket.cricket_management.controller;

import edu.ijse.socket.cricket_management.entity.Comment;
import edu.ijse.socket.cricket_management.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping("/add")
    public ResponseEntity<Comment> addComment(@RequestBody Comment comment){
        return ResponseEntity.ok(commentService.addComment(comment));
    }

    @GetMapping("/{targetType}/{targetId}")
    public ResponseEntity<List<Comment>> getComments(
            @PathVariable String targetType,
            @PathVariable Long targetId){
        return ResponseEntity.ok(commentService.getComments(targetType, targetId));
    }

    @GetMapping("/replies/{parentId}")
    public ResponseEntity<List<Comment>> replies(@PathVariable Long parentId){
        return ResponseEntity.ok(commentService.getReplies(parentId));
    }

    @PostMapping("/like/{id}")
    public ResponseEntity<Void> likeComment(@PathVariable Long id){
        Comment comment = commentService.likeComment(id);
        if(comment == null){
            return ResponseEntity.notFound().build();
        }
        comment.setLikes(comment.getLikes() + 1);
        commentService.saveComment(comment);
        return ResponseEntity.ok().build();
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable Long id, @RequestParam Long userId){
//        commentService.deleteComment(id, userId);
//        return ResponseEntity.ok().build();
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id, @RequestParam Long userId){
        try{
            commentService.deleteComment(id, userId);
            return ResponseEntity.ok("Comment deleted successfully");
        } catch(RuntimeException e){
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

}
