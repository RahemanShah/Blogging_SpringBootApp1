package in.RahemanBlog.Service;

import in.RahemanBlog.Payloads.CommentDto;

public interface CommentService {

	public CommentDto createComment(CommentDto cdto, Integer postId, Integer userIds);
	
	public void deleteComment(Integer commId);
}
