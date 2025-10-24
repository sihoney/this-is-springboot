package com.study.project.service;


import java.util.List;

import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.study.project.dto.MemberRequest;
import com.study.project.dto.MemberResponse;
import com.study.project.model.Member;
import com.study.project.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

//    01. 회원 생성 및 조회
    public MemberResponse create(MemberRequest memberRequest) {
        Member member =  Member.builder()
                .name(memberRequest.getName())
                .email(memberRequest.getEmail())
                .age(memberRequest.getAge())
                .enabled(true).build(); // default enabled is true
        memberRepository.save(member);
        return mapToMemberResponse(member);
    }

//    트랜잭션 (여러 작업을 하나의 작업처럼 묶어서 실행)
    @Transactional
    public List<MemberResponse> createList(List<MemberRequest> memberRequests) {
        List<MemberResponse> memberResponseList = memberRequests.stream()
        		.map(this::create)
        		.toList();
        return memberResponseList;
    }

    public MemberResponse findById(Long id) {
        Member member = memberRepository.findById(id)
        		.orElseThrow(NotFoundException::new); // 커스텀 예외 발생 (=404)
        return mapToMemberResponse(member);
    }

    public List<MemberResponse> findAll(String name) {
        if (name == null || name.isBlank()) {
            return memberRepository
                    .findAll()
                    .stream() // 반복문보다는 '자바 스트림'과 '람다 형식' 권장 (가독성과 코드 양)
                    .map(this::mapToMemberResponse)
                    .toList();
        } else {
            return memberRepository
                    .findByNameContainingOrderByNameAsc(name)
                    .stream()
                    .map(this::mapToMemberResponse)
                    .toList();
        }
    }

//    02. 회원 수정 및 삭제
    public MemberResponse update(Long id, MemberRequest memberRequest) {
        Member member = memberRepository.findById(id)
        		.orElseThrow(NotFoundException::new); 
        
        // password, enabled 필드를 유지해야 하므로 나머지 항목들만 업데이트
        member.setName(memberRequest.getName());
        member.setEmail(memberRequest.getEmail());
        member.setAge(memberRequest.getAge());
        
        memberRepository.save(member);
        
        return mapToMemberResponse(member);
    }

    public MemberResponse patch(Long id, MemberRequest memberRequest) {
        Member member = memberRepository.findById(id)
        		.orElseThrow(NotFoundException::new);
        
        // 전달된 값이 있는 필드만 업데이트
        if (memberRequest.getName() != null) member.setName(memberRequest.getName());
        if (memberRequest.getEmail() != null) member.setEmail(memberRequest.getEmail());
        if (memberRequest.getAge() != null) member.setAge(memberRequest.getAge());
        
        memberRepository.save(member);
        
        return mapToMemberResponse(member);
    }

    public void deleteById(Long id) {
        Member member = memberRepository.findById(id)
        		.orElseThrow(NotFoundException::new);
        memberRepository.delete(member);
    }

//    00. Member --> MemberResponse (DTO)
    private MemberResponse mapToMemberResponse(Member member) {
        return MemberResponse.builder()
                .id(member.getId())
                .name(member.getName())
                .email(member.getEmail())
                .age(member.getAge())
                .build();
    }
}
