package com.student.Joblisting.repository;

import com.student.Joblisting.modal.Post;

import java.util.List;

public interface SearchRepository {

    List<Post> findByText(String text);
}
