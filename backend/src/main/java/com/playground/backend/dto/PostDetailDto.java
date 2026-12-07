package com.playground.backend.dto;

/**
 * 글 상세용 DTO*/

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PostDetailDto {
    private String title;
    private String date;
    private String description;
    private String content;
    private String filename;
    private String category;     // 수정 화면에서 기존 카테고리를 그대로 불러오기 위해 필요
}
