

/*import com.BlogApplication.model.post;
import com.BlogApplication.repository.PostRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRespository repo;


    public List<post> getAll()
    {
        return repo.findAll();
    }



    public post getOne(Long id)
    {
    return repo.findById(id).orElseThrow();
    }



    public  post create(post p)
    {
     return repo.save(p);
    }


    public void delete(Long id)
    {
        repo.deleteById(id);
    }

    public post update(Long id,post p)
    {
        post pre=repo.findById(id).orElseThrow();
        pre.setTitle(post.getTitle());

        return repo.save(pre);
    }
}*/

package com.BlogApplication.Service;

import com.BlogApplication.model.post;
import com.BlogApplication.repository.PostRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRespository repo;

    // Get all posts
    public List<post> getAll() {
        return repo.findAll();
    }

    // Get one post
    public post getOne(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new RuntimeException("Post not found")
        );
    }

    // Create post
    public post create(post p) {
        return repo.save(p);
    }

    // Delete post
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // Update post
    public post update(Long id, post p) {

        post pre = repo.findById(id).orElseThrow(
                () -> new RuntimeException("Post not found")
        );

        pre.setTitle(p.getTitle());
        pre.setContent(p.getContent());
        pre.setAuthor(p.getAuthor());

        return repo.save(pre);
    }
}

