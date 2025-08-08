package com.vmware.vapi.internal.protocol.server.rpc.http.util;

import java.io.File;
import org.apache.commons.lang.Validate;

public final class FileUtil {
   static final String CLASSPATH_URL_PREFIX = "classpath:";
   static final String FILE_SYSTEM_URL_PREFIX = "file:";

   private FileUtil() {
   }

   public static String getAbsoluteFilename(String path) {
      Validate.notNull(path);
      if (path.startsWith("classpath:")) {
         ClassLoader loader = FileUtil.class.getClassLoader();
         return loader.getResource(stripPrefix(path)).getPath();
      } else {
         if (path.startsWith("file:")) {
            path = stripPrefix(path);
         }

         return (new File(path)).getAbsolutePath();
      }
   }

   private static String stripPrefix(String path) {
      int indexOfColon = path.indexOf(58);
      return indexOfColon >= 0 ? path.substring(indexOfColon + 1) : path;
   }
}
