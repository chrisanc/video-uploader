package com.example.demo.domain.exceptions;

import com.example.demo.domain.exceptions.base.ResourceNotFoundException;

public class VideoNotFoundException extends ResourceNotFoundException {
    public VideoNotFoundException(Object videoId) {
        super("Video", videoId);
    }
}
