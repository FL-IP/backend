package com.exmple.fiip_backend.playlist.service;

import java.util.List;

public class TagReq {

    private List<String> tags;

    public TagReq() {}

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
}