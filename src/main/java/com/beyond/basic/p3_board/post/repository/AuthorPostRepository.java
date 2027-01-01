package com.beyond.basic.p3_board.post.repository;

import com.beyond.basic.p3_board.author.domain.Author;
import com.beyond.basic.p3_board.post.domain.AuthorPost;
import com.beyond.basic.p3_board.post.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AuthorPostRepository  extends JpaRepository<AuthorPost, Long> {

    List<AuthorPost> findByPostId(Long postId);

//    Optional<AuthorPost> findByPostAndAuthor(Post post, Author author);
}
