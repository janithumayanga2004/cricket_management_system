package edu.ijse.socket.cricket_management.service;

import edu.ijse.socket.cricket_management.entity.Comment;
import edu.ijse.socket.cricket_management.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepo; // ✅ use this consistently

    // Add new comment (root or reply)
    public Comment addComment(Comment comment){
        return commentRepo.save(comment);
    }

    // Get comments for target (TEAM / PLAYER / MATCH / STATISTICS ...)
    public List<Comment> getComments(String targetType, Long targetId){
        return commentRepo.findByTargetTypeAndTargetIdOrderByCreatedAtDesc(targetType, targetId);
    }

    // Get replies for a specific parent comment
    public List<Comment> getReplies(Long parentId) {
        return commentRepo.findByParent_Id(parentId);
    }

    // Like a comment
    public Comment likeComment(Long id) {
        Comment c = commentRepo.findById(id).orElseThrow(() -> new RuntimeException("Comment not found"));
        c.setLikes(c.getLikes() + 1); // ✅ safe, default is 0
        return commentRepo.save(c);
    }



//    public void deleteComment(Long commentId, Long userId) {
//        Comment comment = commentRepo.findById(commentId)
//                .orElseThrow(() -> new RuntimeException("Comment not found"));
//
//        if(!comment.getUserId().equals(userId)){
//            throw new RuntimeException("You are not authorized to delete this comment");
//        }
//
//        commentRepo.delete(comment);
//    }

    public void deleteComment(Long commentId, Long userId) {
        Comment comment = commentRepo.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        if(!comment.getUserId().equals(userId)){
            throw new RuntimeException("You are not authorized to delete this comment");
        }

        // Delete child replies recursively
        deleteReplies(comment);

        // Delete parent comment
        commentRepo.delete(comment);
    }

    private void deleteReplies(Comment parent){
        List<Comment> replies = commentRepo.findByParent(parent);
        for(Comment reply : replies){
            deleteReplies(reply); // recursive delete for nested replies
            commentRepo.delete(reply);
        }
    }


    // Get comment by ID
    public Comment getCommentById(Long id) {
        return commentRepo.findById(id).orElse(null); // ✅ use commentRepo
    }

    // Save / update comment
    public Comment saveComment(Comment comment) {
        return commentRepo.save(comment); // ✅ use commentRepo
    }
}
