package com.app.blog.graphql.resolvers;

import com.app.blog.model.Post;
import com.app.blog.model.User;
import com.app.blog.model.Profile;
import com.app.blog.repository.PostRepository;
import com.app.blog.repository.UserRepository;
// import com.app.blog.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.Argument;

import java.time.LocalDateTime;
import java.util.Optional;

@Controller
public class MutationResolver {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    // @Autowired
    // private ProfileRepository profileRepository;

    @MutationMapping
    public Post createPost(@Argument String title, @Argument String content, @Argument Long authorId) {
        User author = userRepository.findById(authorId)
        .orElseThrow(() -> new RuntimeException("User not found"));
        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setAuthor(author);  
        post.setAuthorId(authorId);
        post.setPublished(false);
        post.setCreatedAt(LocalDateTime.now());
        post.setUpdatedAt(LocalDateTime.now());
        return postRepository.save(post);
    }

    @MutationMapping
    public Post updatePost(@Argument Long id, @Argument String title, @Argument String content, @Argument Boolean published) {
        Optional<Post> optionalPost = postRepository.findById(id);
        if (!optionalPost.isPresent()) {
            throw new RuntimeException("Post not found");
        }
        Post post = optionalPost.get();
        if (title != null) post.setTitle(title);
        if (content != null) post.setContent(content);
        if (published != null) post.setPublished(published);
        post.setUpdatedAt(LocalDateTime.now());
        return postRepository.save(post);
    }

    @MutationMapping
    public boolean deletePost(@Argument Long id) {
        postRepository.deleteById(id);
        return true;
    }
    
    @MutationMapping
    public User createUser(@Argument String email, @Argument String name, @Argument String password, @Argument String bio) {
        User user = new User();
        user.setEmail(email);
        user.setName(name);
        user.setPassword(password);
        user.setBio(bio);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        Profile profile = new Profile();
        profile.setBio(bio);
        profile.setCreatedAt(LocalDateTime.now());
        profile.setUpdatedAt(LocalDateTime.now());

        
        profile.setUser(user);  
        user.setProfile(profile); 

        User savedUser = userRepository.save(user);

        return savedUser;
    }

    // @MutationMapping
    // public User updateUser(@Argument Long id, @Argument String name, @Argument String password, @Argument String bio) {
    //     Optional<User> optionalUser = userRepository.findById(id);
    //     if (!optionalUser.isPresent()) {
    //         throw new RuntimeException("User not found");
    //     }
    //     User user = optionalUser.get();
    //     if (name != null) user.setName(name);
    //     if (password != null) user.setPassword(password);
    //     if (bio != null) user.setBio(bio);
    //     user.setUpdatedAt(LocalDateTime.now());
    //     return userRepository.save(user);
    // }

    @MutationMapping
    public boolean deleteUser(@Argument Long id) {
        userRepository.deleteById(id);
        return true;
    }

}
