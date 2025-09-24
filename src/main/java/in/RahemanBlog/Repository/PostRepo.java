package in.RahemanBlog.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import in.RahemanBlog.Entity.Category;
import in.RahemanBlog.Entity.Post;
import in.RahemanBlog.Entity.User;

public interface PostRepo extends JpaRepository<Post, Integer> {

	
	public List<Post> findByUser(User user);
	
	public List<Post> findByCategory(Category category);
	
	@Query("select p from Post p where p.title like :key")
	public List<Post> searchByTitleContaining(@Param("key") String title);
	
	/*
	   if u take query like that it will search key and value aslo means if ur title is sprinBoot 3 and 
	   you are searching only 3 then 3 releted search data will represent
	   
	*/
	
}

