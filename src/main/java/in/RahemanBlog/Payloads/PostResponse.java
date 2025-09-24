package in.RahemanBlog.Payloads;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostResponse {

	
	private List<PostDto> Content;
	
	private Integer pageNumber;
	private Integer pageSize;
	private long totalElement;
	private Integer totalPages;
	private boolean lastPages;
}
