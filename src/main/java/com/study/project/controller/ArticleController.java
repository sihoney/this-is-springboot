package com.study.project.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.study.project.dto.ArticleRequest;
import com.study.project.dto.ArticleResponse;
import com.study.project.service.ArticleService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {
    private final ArticleService articleService;

//    1. 전체 조회
//    required=false --> null 값 전달 가능
    //@GetMapping
    public List<ArticleResponse> getAll(
    		@RequestParam(name= "memberId", required=false) Long memberId
    ) {
        if (memberId == null) {
            return articleService.findAll();
        } else {
            return articleService.findByMemberId(memberId);
        }
    }

    // http://localhost:8080/api/articles?page=1&size=3&sort=title,asc&sort=description,desc
    @GetMapping
    public Page<ArticleResponse> getAllWithPageable(@PageableDefault(page=0, size=10, sort="id", direction= Sort.Direction.DESC) Pageable pageable, @RequestParam(name= "memberId", required=false) Long memberId) {
        if (memberId == null) {
            return articleService.findAll(pageable);
        } else {
            return articleService.findByMemberId(memberId, pageable);
        }
    }

//   2. 특정 게시글 조회
    @GetMapping("/{id}")
    public ArticleResponse get(@PathVariable("id") Long id) {
        return articleService.findById(id);
    }

//    3. 게시글 수정
    @PutMapping("/{id}")
    public ArticleResponse put(@PathVariable("id") Long id, @RequestBody ArticleRequest articleRequest) {
        return articleService.update(id, articleRequest);
    }

//    4. 게시글 삭제
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        articleService.delete(id);
    }
}
