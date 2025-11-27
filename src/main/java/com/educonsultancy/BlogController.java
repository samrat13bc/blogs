package com.educonsultancy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.educonsultancy.exception.ResourceNotFoundException;




@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/blog")

public class BlogController {
	
	@Autowired
	private BlogRepository repo;
	
	@GetMapping("/blogs")
	public List<Blog> getAllBlogs(){
		return repo.findAll();
	}
	
	@GetMapping("/blogs/{bid}")
	public ResponseEntity<Blog> getBlogsById(@PathVariable(value = "bid") Long id) 
			throws ResourceNotFoundException
	{
		Blog blog = repo.findById(id).
				orElseThrow(() -> new ResourceNotFoundException("Blog Not Found for this id ::" + id));
		
		return ResponseEntity.ok().body(blog);
	}
	
	@PostMapping("/blogs")
	public Blog saveCommentMessage(@RequestBody Blog blog) {
		
		return repo.save(blog);
		
	}
	
	@PutMapping("/blogs/{bid}")
	public ResponseEntity<Blog> updateBlog(@PathVariable(value = "bid") Long id,
			@Valid @RequestBody Blog blogDetails) throws ResourceNotFoundException{
		Blog blog = repo.findById(id).
				orElseThrow(() -> new ResourceNotFoundException("Blog Not found for this id ::" + id));
		
		blog.setName(blogDetails.getName());
		blog.setEmailId(blogDetails.getEmailId());
		blog.setWebsite(blogDetails.getWebsite());
		blog.setComment(blogDetails.getComment());
		
		final Blog updateBlog = repo.save(blog);
		
		return ResponseEntity.ok(updateBlog);
	}
	
	
	@DeleteMapping("/blogs/{bid}")
	public Map<String, Boolean> deleteBlog(@PathVariable(value = "bid") Long id)
	throws ResourceNotFoundException{
		Blog blog = repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Blog not found for this id ::"+id));
		repo.delete(blog);
		
		Map<String, Boolean> response = new HashMap<>();
		response.put("deleted", Boolean.TRUE);
		return response;
		
	}
	

}
