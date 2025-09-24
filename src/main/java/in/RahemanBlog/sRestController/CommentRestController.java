package in.RahemanBlog.sRestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.RahemanBlog.Payloads.CommentDto;
import in.RahemanBlog.Service.CommentService;

@RestController
@RequestMapping("/comments")
public class CommentRestController {

	@Autowired
	private CommentService cService;
	
	@PostMapping("/create/{postId}/{userIds}")
	public ResponseEntity<CommentDto> createComment(
			
			@RequestBody CommentDto cdto, 
			@PathVariable Integer postId, 
			@PathVariable Integer userIds){
		
		 CommentDto createComment = cService.createComment(cdto, postId, userIds);
		 return new ResponseEntity<CommentDto>(createComment, HttpStatus.CREATED);
	}
	
	
	@DeleteMapping("/delete/{commId}")
	public ResponseEntity<String> deleteComment(@PathVariable Integer commId){
		
		cService.deleteComment(commId);
		String Message = "Comment Successfully"+commId+"Deleted";
		
		return new ResponseEntity<String>(Message, HttpStatus.OK);
	}
}
