package com.projectboard.repository;

import com.projectboard.model.ProjectIdea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectIdeaRepository extends JpaRepository<ProjectIdea, Integer> {
    
    // Find trending ideas by upvotes (descending)
    List<ProjectIdea> findAllByOrderByUpvotesDesc();
    
    // Find ideas by recent activity (most recent first)
    List<ProjectIdea> findAllByOrderByCreatedAtDesc();
    
    // Filter by category
    List<ProjectIdea> findByCategory(String category);
    
    // Filter by category and sort by upvotes
    List<ProjectIdea> findByCategoryOrderByUpvotesDesc(String category);
    
    // Find ideas by tag name
    @Query("SELECT p FROM ProjectIdea p JOIN p.tags t WHERE t.name = :tagName")
    List<ProjectIdea> findByTagName(@Param("tagName") String tagName);
    
    // Find ideas by tag name and sort by upvotes
    @Query("SELECT p FROM ProjectIdea p JOIN p.tags t WHERE t.name = :tagName ORDER BY p.upvotes DESC")
    List<ProjectIdea> findByTagNameOrderByUpvotesDesc(@Param("tagName") String tagName);
}
