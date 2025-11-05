package com.octl2.api.dto.reponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

import java.io.Serializable;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PageResponse<T>implements Serializable {
    private int pageNo;
    private int pageSize;
    private int totalPage;
    private T items;

}
