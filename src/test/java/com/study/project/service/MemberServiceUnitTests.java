package com.study.project.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.study.project.dto.MemberResponse;
import com.study.project.model.Member;
import com.study.project.repository.MemberRepository;

@SpringBootTest
public class MemberServiceUnitTests {
    @MockitoBean
    private MemberRepository memberRepository;

    @Autowired
    private MemberService memberService;

    @Test
    public void findById() {
//    	모방 객체 선언
        when(memberRepository.findById(1L))
	        .thenReturn(Optional.ofNullable(Member.builder()
	                .id(1L)
	                .name("윤서준")
	                .email("SeojunYoon@hanbit.co.kr")
	                .age(10).build())
	        );

        MemberResponse memberResponse = memberService.findById(1L);

        assertThat(memberResponse.getId()).isEqualTo(1L);
        assertThat(memberResponse.getName()).isEqualTo("윤서준");
        assertThat(memberResponse.getEmail()).isEqualTo("SeojunYoon@hanbit.co.kr");
        assertThat(memberResponse.getAge()).isEqualTo(10);
    }
}
