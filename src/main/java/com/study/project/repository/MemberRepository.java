package com.study.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.study.project.model.Member;

public interface MemberRepository extends JpaRepository<Member, Long>{

}
