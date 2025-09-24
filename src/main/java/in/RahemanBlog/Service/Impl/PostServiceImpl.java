package in.RahemanBlog.Service.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import in.RahemanBlog.Entity.Category;
import in.RahemanBlog.Entity.Post;
import in.RahemanBlog.Entity.User;
import in.RahemanBlog.Payloads.PostDto;
import in.RahemanBlog.Payloads.PostResponse;
import in.RahemanBlog.Repository.PostRepo;
import in.RahemanBlog.Repository.UserRepo;
import in.RahemanBlog.Repository.categoryRepo;
import in.RahemanBlog.Service.PostService;
import in.RahemanBlog.sException.ResourceNotFoundExcption;
import net.bytebuddy.asm.Advice.OffsetMapping.Sort;

@Service
public class PostServiceImpl implements PostService {

	
	@Autowired
	private PostRepo postRepo;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private categoryRepo catRepo;
	
	
	//in create post we have to fetch post data, what is category of post, what is user of that post means who posted by user

	//http://localhost:8080/api/user/5/category/13/post
	@Override
	public PostDto createPost(PostDto dto, Integer userId, Integer catId) {
		
		
		User userData = userRepo.findById(userId).orElseThrow(
				() -> new ResourceNotFoundExcption("user", "userId", userId));
		
	    Category categoryData = catRepo.findById(catId).orElseThrow( 
		         () -> new ResourceNotFoundExcption("category", "categoryId", catId));
	    
	    
		Post post = mapper.map(dto, Post.class);
				
		post.setImageName("default.png");
		post.setAddedDate(new Date());
		
		post.setUser(userData);
		post.setCategory(categoryData);
		
		
		Post newPost = postRepo.save(post);
		
		return mapper.map(newPost, PostDto.class);
	}

	
	//update Post
	
	@Override
	public PostDto updatePost(PostDto dto, Integer id) {
		
		Post updatePost = postRepo.findById(id).orElseThrow(
				() -> new ResourceNotFoundExcption("post", "postId", id));
		
		updatePost.setTitle(dto.getTitle());
		updatePost.setContent(dto.getContent());

		Post updPost = postRepo.save(updatePost);
		
		return mapper.map(updPost, PostDto.class);
	}
	
	//delete Post

	@Override
	public void DeletePost(Integer id) {
         
		Post deletePost = postRepo.findById(id).orElseThrow(
				() -> new ResourceNotFoundExcption("post", "postId", id)
		);
		
		postRepo.delete(deletePost);
	}

	
	// get All Posts
	
	
	@Override
	public PostResponse getAllPosts(Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
		
		/*  //you can use if else statement like that
		 
		        org.springframework.data.domain.Sort sort = (sortDir.equalsIgnoreCase("asending") 
				? org.springframework.data.domain.Sort.by(sortBy).ascending() 
			    : org.springframework.data.domain.Sort.by(sortBy).descending();
		*/
		
		 org.springframework.data.domain.Sort sort  = null;
		 
		if(sortDir.equalsIgnoreCase("asending")) {
			sort = org.springframework.data.domain.Sort.by(sortBy).ascending();
		}else {
			sort = org.springframework.data.domain.Sort.by(sortBy).descending();
		}
		
		 PageRequest pagable = PageRequest.of(pageNumber, pageSize, sort);
		
		Page<Post> pagePost = postRepo.findAll(pagable);
		List<Post> content = pagePost.getContent();
		
		
		ArrayList<PostDto> dtoArr = new ArrayList<>();
		
		for(Post postData : content) {
			dtoArr.add(mapper.map(postData, PostDto.class));
		}
		
		PostResponse postResponse = new PostResponse();
		
		postResponse.setContent(dtoArr);
		postResponse.setPageNumber(pagePost.getNumber());
		postResponse.setPageSize(pagePost.getSize());
		postResponse.setTotalElement(pagePost.getTotalElements());
		
		postResponse.setTotalPages(pagePost.getTotalPages());
		postResponse.setLastPages(pagePost.isLast());
		
		return postResponse;
		
		//6 : 52 : 00 minit to continue class tomorrow
	}

	
	
	//get single post by id
	
	@Override
	public PostDto getPostById(Integer id) {
		
		Post postId = postRepo.findById(id).orElseThrow(
		           () -> new ResourceNotFoundExcption("post", "postId", id));
		
		Post getOnePost = postRepo.save(postId);
		
		return mapper.map(getOnePost, PostDto.class);
	}
	
	

	//get all posts by calling category id, bcoz 1 category having multiple posts,
	//so our tast is to call by using 1 category to call all post which is on category id
	
	@Override
	public List<PostDto> getAllPostByCategoryId(Integer id) {
		
		Category categorys = catRepo.findById(id).orElseThrow(
		           () -> new ResourceNotFoundExcption("category", "catId", id));
		
		List<Post> postData = postRepo.findByCategory(categorys);
		
		ArrayList<PostDto> dtoArr = new ArrayList<>();
		
		for(Post posts : postData) {
			dtoArr.add(mapper.map(posts, PostDto.class));
		}
		
		return dtoArr;
		
	}

	
	//get all posts by using user Id
	
	@Override
	public List<PostDto> getAllPostsByUserId(Integer id) {
		
		User userId = userRepo.findById(id).orElseThrow(
				  () -> new ResourceNotFoundExcption("user", "userId", id));
		
		List<Post> userData = postRepo.findByUser(userId);
		
		ArrayList<PostDto> dtoArr = new ArrayList<>();
		
		for(Post data : userData) {
			dtoArr.add(mapper.map(data, PostDto.class));
		}
		
		return dtoArr;
	}
	

//search posts
	//if u r sereach in key or value that % percentage should be there
	
	@Override
	public List<PostDto> searchAllPosts(String title) {

		List<Post> searchPosts = postRepo.searchByTitleContaining("%"+title+"%");
		
		List<PostDto> dtoArr = new ArrayList<>();
		for(Post data : searchPosts) {
			dtoArr.add(mapper.map(data, PostDto.class));
		}
		return dtoArr;
	}

}
