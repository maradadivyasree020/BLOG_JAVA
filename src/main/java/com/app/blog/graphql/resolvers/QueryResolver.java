package com.app.blog.graphql.resolvers;

import com.app.blog.model.Post;
import com.app.blog.model.User;
// import com.app.blog.model.Profile;
import com.app.blog.repository.PostRepository;
import com.app.blog.repository.UserRepository;
// import com.app.blog.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.Argument;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Controller
public class QueryResolver {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    // @Autowired
    // private ProfileRepository profileRepository;

    @QueryMapping
    public List<Post> posts() {
        List<Post> posts = postRepository.findAll();
        System.out.println("IN POSTS");
        return posts != null ? posts : Collections.emptyList();
    }

    @QueryMapping
    public Optional<Post> post(@Argument Long id) {
        return postRepository.findById(id);
    }

    @QueryMapping
    public List<User> users() {
        return userRepository.findAll();
    }

    @QueryMapping
    public Optional<User> user(@Argument Long id) {
        return userRepository.findById(id);
    }

}
