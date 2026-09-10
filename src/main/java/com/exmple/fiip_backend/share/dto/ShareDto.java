package com.exmple.fiip_backend.share;

package share.dto;

public class ShareDto {

    private String shareUrl;
    private String shareToken;

    public ShareDto(String shareUrl, String shareToken) {
        this.shareUrl = shareUrl;
        this.shareToken = shareToken;
    }

    public String getShareUrl() { return shareUrl; }
    public String getShareToken() { return shareToken; }
}