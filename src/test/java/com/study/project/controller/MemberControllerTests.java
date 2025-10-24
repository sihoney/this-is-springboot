package com.study.project.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.study.project.dto.MemberRequest;
import com.study.project.dto.MemberResponse;

@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("사용자 컨트롤러 테스트")
public class MemberControllerTests {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("사용자 생성 테스트")
    public void create() throws Exception {
        // (1) 생성 요청할 회원 정보를 리스트 형식으로 작성
        MemberRequest memberRequest = MemberRequest.builder()
                .name("윤서준")
                .email("SeojunYoon@hanbit.co.kr")
                .age(10).build();

        // (2) 회원 목록을 HTTP Request Body에 넣기 위해 JSON 스트링으로 변환
        String requestString = objectMapper.writeValueAsString(memberRequest);

        // (3) MockMvc를 사용해 RESTful API 호출 시 사용할 HTTP Method, URI,
        // Content Type, Request Body를 설정한다.
        RequestBuilder requestBuilder = MockMvcRequestBuilders.post("/api/members")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .content(requestString);

        // (4) MockMvc를 사용해 POST /api/members를 호출하고
        // 그 결과 status가 2xx 성굑이며 반환된 콘텐츠가 JSON인지를 검증       
        MvcResult mvcResult = mockMvc.perform(requestBuilder)
                .andExpect(status().is2xxSuccessful())
                .andReturn();

        // (5) 반환된 결과는 다시 ObjectMapper를 사용해 JSON에서 Object로 변환
        MemberResponse memberResponse = objectMapper.readValue(
        		mvcResult.getResponse().getContentAsByteArray(), 
        		MemberResponse.class
        );

        // (6) AssertJ를 사용해 검증
        assertThat(memberResponse).isNotNull();
        assertThat(memberResponse.getId()).isGreaterThan(0);
        assertThat(memberResponse.getName()).isEqualTo("윤서준");
    }
}
