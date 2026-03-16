package com.qst.crop.dao;

import com.qst.crop.entity.Comment;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface CommentDao {
    int deleteByPrimaryKey(Integer commentId);

    int insert(Comment record);

    int insertSelective(Comment record);

    Comment selectByPrimaryKey(Integer commentId);

    int updateByPrimaryKeySelective(Comment record);

    int updateByPrimaryKey(Comment record);


    List<Comment> selectByOrderId(Integer orderId);
}
