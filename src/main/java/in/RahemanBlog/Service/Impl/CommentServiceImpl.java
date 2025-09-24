package in.RahemanBlog.Service.Impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.RahemanBlog.Entity.Comment;
import in.RahemanBlog.Entity.Post;
import in.RahemanBlog.Entity.User;
import in.RahemanBlog.Payloads.CommentDto;
import in.RahemanBlog.Repository.CommentRepo;
import in.RahemanBlog.Repository.PostRepo;
import in.RahemanBlog.Repository.UserRepo;
import in.RahemanBlog.Service.CommentService;
import in.RahemanBlog.sException.ResourceNotFoundExcption;

@Service
public class CommentServiceImpl implements CommentService {
	
	
	@Autowired
	private CommentRepo cRepo;

	@Autowired
	private PostRepo pRepo;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private UserRepo uRepo;
	
	
	//create Comments
	
	@Override
	public CommentDto createComment(CommentDto cdto, Integer postId, Integer userIds) {
		
		Post postIds = pRepo.findById(postId).orElseThrow( 
				() -> new ResourceNotFoundExcption("post", "PostId", postId));
		
		User userData = uRepo.findById(userIds).orElseThrow( 
				() -> new ResourceNotFoundExcption("User", "UserIds", userIds));
		
		
		Comment comment = mapper.map(cdto, Comment.class);
		comment.setId(cdto.getId());
		comment.setContents(cdto.getContents());
		comment.setPost(postIds);
		comment.setUser(userData);
		
		Comment saveComment = cRepo.save(comment);
		
		return mapper.map(saveComment, CommentDto.class);
	}

	
	//delete Commnet
	@Override
	public void deleteComment(Integer commId) {

		Comment commentIds = cRepo.findById(commId).orElseThrow( 
				() -> new ResourceNotFoundExcption("comment", "CommentId", commId));
		
		cRepo.delete(commentIds);
	}

}
