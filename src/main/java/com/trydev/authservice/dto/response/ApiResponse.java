package com.trydev.authservice.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    @Builder.Default
    int code = 200;
    String message;
    T data;
    Metadata metadata;

    public static <T> ApiResponse<List<T>> toPage(int code, String message, Page<T> page) {
        return ApiResponse.<List<T>>builder()
                .code(code)
                .message(message)
                .data(page.getContent())
                .metadata(Metadata.builder()
                        .page(page.getNumber())
                        .size(page.getSize())
                        .total(page.getTotalElements())
                        .totalPage(page.getTotalPages())
                        .build())
                .build();
    }
}
