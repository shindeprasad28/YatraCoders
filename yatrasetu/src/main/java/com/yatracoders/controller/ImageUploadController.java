package com.yatracoders.controller;

import java.io.File;
import java.util.Map;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.yatracoders.config.CloudinaryConfig;

public class ImageUploadController {

    public String imageUpload(File file) {

        if (file == null || !file.exists()) {
            return null;
        }

        Cloudinary cloudinary =
                CloudinaryConfig.getCloudinary();

        try {

            Map<String, Object> result =
                    cloudinary.uploader()
                            .upload(
                                    file,
                                    ObjectUtils.asMap(
                                            "resource_type",
                                            "image"
                                    )
                            );

            return String.valueOf(
                    result.get("secure_url")
            );

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}