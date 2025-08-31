package com.cooperfilme.system.adapter.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter

@Setter
@Builder
public class VoteRequest {
    private boolean approved;
}
