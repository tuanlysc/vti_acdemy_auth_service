package com.trydev.authservice.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Metadata {
    Integer page;
    Integer size;
    Long total;
    Integer totalPage;
}
