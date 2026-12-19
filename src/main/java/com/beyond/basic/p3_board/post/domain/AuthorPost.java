package com.beyond.basic.p3_board.post.domain;

import com.beyond.basic.p3_board.author.domain.Author;
import com.beyond.basic.p3_board.common.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
public class AuthorPost extends BaseEntity {

    private Long postId;
    private Long authorId;
//    @ManyToOne(fetch = FetchType.LAZY)
//    private Post post;
//    @ManyToOne(fetch = FetchType.LAZY)
//    private Author author;
}
