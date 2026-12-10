package com.yatracoders.config;

import com.cloudinary.Cloudinary;
import java.util.HashMap;
import java.util.Map;

public class CloudinaryConfig {
   public static Cloudinary cloudinary;

   public CloudinaryConfig() {
   }

   public static Cloudinary getCloudinary() {
      if (cloudinary == null) {
         Map<String, Object> config = new HashMap();
         config.put("cloud_name", "lb3atznw");
         config.put("api_key", "529945912374455");
         config.put("api_secret", "rPK_Mvp3cmv9K-ke9sReypwWX3w");
         config.put("secure", true);
         cloudinary = new Cloudinary(config);
      }

      return cloudinary;
   }
}