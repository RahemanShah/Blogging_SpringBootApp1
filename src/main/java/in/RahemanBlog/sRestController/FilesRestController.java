package in.RahemanBlog.sRestController;



import java.io.IOException;
import java.io.InputStream;

import javax.servlet.http.HttpServletResponse;

import org.hibernate.engine.jdbc.StreamUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import in.RahemanBlog.Payloads.PostDto;
import in.RahemanBlog.Service.FileService;
import in.RahemanBlog.Service.PostService;

@RestController
@RequestMapping("/file")
public class FilesRestController {
	
	@Autowired
	private FileService fileservice;
	
	@Autowired
	private PostService postservice;

	@Value("${project.image}")
	private String path;
	
	//upload image
	
	@PostMapping("/image/upload/{postId}")
	public ResponseEntity<PostDto> uploadPostImage(
			
			@RequestParam("image") MultipartFile image,
			@PathVariable Integer postId
			
			) throws IOException 
	
	{
		PostDto postById = postservice.getPostById(postId);
		
		String fileName = fileservice.uploadImage(path, image);
		postById.setImageName(fileName);
		
		PostDto updatePost = postservice.updatePost(postById, postId);	
		
		return new ResponseEntity<PostDto>(updatePost, HttpStatus.OK);
	}
	
	
	@GetMapping(value ="/post/image/{imageName}", produces = MediaType.IMAGE_JPEG_VALUE)
	public void DownloadImage(
			
			@PathVariable("imageName") String imageName,
			HttpServletResponse response
			
			) throws IOException
	
	{
		InputStream resource = fileservice.getResource(path, imageName);
		response.setContentType(MediaType.IMAGE_JPEG_VALUE);
		StreamUtils.copy(resource, response.getOutputStream());
	}

}
