package in.RahemanBlog.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.RahemanBlog.Entity.Comment;

public interface CommentRepo extends JpaRepository<Comment, Integer> {

}
