package com.qst.crop.service;

import com.qst.crop.entity.Comment;

import java.util.List;

public interface CommentService {
    void add(Comment comment);
    List<Comment> selectByOrderId(Integer orderId);

    List<Comment> selectAllComments();
}
