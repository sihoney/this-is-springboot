package com.study.project.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.study.project.dto.ArticleRequest;
import com.study.project.dto.ArticleResponse;
import com.study.project.exception.NotFoundException;
import com.study.project.model.Article;
import com.study.project.model.Member;
import com.study.project.repository.ArticleRepository;
import com.study.project.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ArticleService {
    private final MemberRepository memberRepository;
    private final ArticleRepository articleRepository;

//    1. 게시글 생성
    public ArticleResponse create(
    		Long memberId, 
    		ArticleRequest articleRequest
    	) {
//        1-1. 회원 조회
    	Member member = memberRepository.findById(memberId).orElseThrow(NotFoundException::new);
        
//    	1-2. 게시글 저장
    	Article article = Article.builder()
                .title(articleRequest.getTitle())
                .description(articleRequest.getDescription())
                .member(member).build();
        articleRepository.save(article);
        
//        1-3. 결과 반환
        return mapToArticleResponse(article);
    }

//    2. 목록 조회
    public List<ArticleResponse> findAll() {
        return articleRepository.findAll()
                .stream()
                .map(this::mapToArticleResponse)
                .toList();
    }

//    3. 특정 회원이 작성한 게시글 목록 조회
    public List<ArticleResponse> findByMemberId(Long memberId) {
//    	3-1. 회원 조회
        Member member = memberRepository.findById(memberId)
        		.orElseThrow(NotFoundException::new);
        
//        3-2. 목록 조회 및 객체 변환
        return articleRepository.findAllByMember(member)
                .stream()
                .map(this::mapToArticleResponse)
                .toList();
    }

    public Page<ArticleResponse> findAll(Pageable pageable) {
        return articleRepository.findAll(pageable)
                .map(this::mapToArticleResponse);
    }

    public Page<ArticleResponse> findByMemberId(Long memberId, Pageable pageable) {
        Member member = memberRepository.findById(memberId).orElseThrow(NotFoundException::new);
        return articleRepository.findAllByMember(member, pageable)
                .map(this::mapToArticleResponse);
    }

	public ArticleResponse findById(Long id) {
	    Article article = articleRepository.findById(id).orElseThrow(NotFoundException::new);
	    return mapToArticleResponse(article);
	}

    public ArticleResponse update(Long id, ArticleRequest articleRequest) {
//    	1. 게시글 확인
        Article article = articleRepository.findById(id)
        		.orElseThrow(NotFoundException::new);
        
//        2. 게시글 수정
        article.setTitle(articleRequest.getTitle());
        article.setDescription(articleRequest.getDescription());
        articleRepository.save(article);
        
//        3. 객체 변환
        return mapToArticleResponse(article);
    }

	public void delete(Long id) {
	    Article article = articleRepository.findById(id)
	    		.orElseThrow(NotFoundException::new);
	    articleRepository.delete(article);
	}

    private ArticleResponse mapToArticleResponse(Article article) {
        return ArticleResponse.builder()
                .id(article.getId())
                .title(article.getTitle())
                .description(article.getDescription())
                .created(article.getCreated())
                .updated(article.getUpdated())
                .memberId(article.getMember().getId())
                .name(article.getMember().getName())
                .email(article.getMember().getEmail()).build();
    }
}
