package edu.ijse.socket.cricket_management.repository;

import edu.ijse.socket.cricket_management.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByTargetTypeAndTargetIdOrderByCreatedAtDesc(String targetType, Long targetId);
    List<Comment> findByParent_Id(Long parentId);
    List<Comment> findByParent(Comment parent);
}
