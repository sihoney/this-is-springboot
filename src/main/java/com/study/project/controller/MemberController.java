package com.study.project.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.study.project.dto.ArticleRequest;
import com.study.project.dto.ArticleResponse;
import com.study.project.dto.MemberRequest;
import com.study.project.dto.MemberResponse;
import com.study.project.service.ArticleService;
import com.study.project.service.MemberService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;
    private final ArticleService articleService;

//    01. 회원 생성
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse post(@RequestBody MemberRequest memberRequest) {
        return memberService.create(memberRequest);
    }
    
//    트랜잭션 (여러 작업을 하나의 작업처럼 묶어서 수행)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public List<MemberResponse> postBatch(@RequestBody List<MemberRequest> memberRequests) {
    	return memberService.createList(memberRequests);   
    }

//    02. 회원 조회
    @GetMapping
    public List<MemberResponse> getAll(@RequestParam(name= "name", required=false) String name) {
        return memberService.findAll(name);
    }

    @GetMapping("/{id}")
    public MemberResponse get(@PathVariable("id") Long id) {
        return memberService.findById(id);
    }

//    03. 회원 수정 (PUT, PATCH)
    @PutMapping("/{id}")
    public MemberResponse put(
    		@PathVariable("id") Long id, 
    		@RequestBody MemberRequest memberRequest
    ) {
        return memberService.update(id, memberRequest);
    }

    @PatchMapping("/{id}")
    public MemberResponse patch(
    		@PathVariable("id") Long id, 
    		@RequestBody MemberRequest memberRequest
    ) {
        return memberService.patch(id, memberRequest);
    }

//    04. 회원 삭제
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        memberService.deleteById(id);
    }

//    게시글 생성
    @PostMapping("/{id}/articles")
    @ResponseStatus(HttpStatus.CREATED)
    public ArticleResponse postArticle(
    		@PathVariable("id") Long id, 
    		@RequestBody ArticleRequest articleRequest
    ) {
        return articleService.create(id, articleRequest);
    }

//    redirect 예제
//    @GetMapping("{id}/articles")
//    public void getArticle(
//    		@PathVariable("id") Long id, 
//    		HttpServletResponse response
//    ) throws ServletException, IOException {
//    		response.sendRedirect("api/articles?memberId = " + id);
//	}
    
//    forward 예제
    @GetMapping("/{id}/articles")
    public void getArticle(
    		@PathVariable("id") Long id, 
    		HttpServletRequest request, 
    		HttpServletResponse response
    ) throws ServletException, IOException {
        request.getSession()
        	.getServletContext()
        	.getRequestDispatcher("/api/articles?memberId=" + id)
        	.forward(request, response);
    }
}
