package com.awolumate.ledgr.tennant.web;

import lombok.Builder;
import lombok.Data;

@Data 
@Builder 
public class ApikeyResponse {
    private  boolean isRevoked;
    private  String apiKey;
}
