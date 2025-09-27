package com.app.blog.graphql.resolvers;

import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import com.app.blog.model.Post;

@Controller
public class PostFieldResolver {

    @SchemaMapping(typeName = "Post", field = "authorId")
    public Long getAuthorId(Post post) {
        return post.getAuthor() != null ? post.getAuthor().getId() : null;
    }

}
