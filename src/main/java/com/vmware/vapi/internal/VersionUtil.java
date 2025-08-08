package com.vmware.vapi.internal;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VersionUtil {
   private static final Logger LOGGER = LoggerFactory.getLogger(VersionUtil.class);
   private static final String RUNTIME_VERSION_RESOURCE_NAME = "vapi_runtime_version.properties";
   private static final String SDK_VERSION_RESOURCE_NAME = "vapi_sdk_version.properties";
   private static final String USER_AGENT = buildUserAgent();

   public static String getUserAgent() {
      return USER_AGENT;
   }

   static String buildUserAgent() {
      StringBuilder builder = new StringBuilder();
      buildUserAgentComponent(loadSdkVersion(), builder);
      buildUserAgentComponent(loadRuntimeVersion(), builder);
      buildJavaComponent(builder);
      buildOsComment(builder);
      return builder.toString();
   }

   static void buildUserAgentComponent(Properties verProperties, StringBuilder builder) {
      if (verProperties != null) {
         builder.append(verProperties.getProperty("component.name")).append('/').append(verProperties.getProperty("component.version")).append(' ');
      }
   }

   static void buildJavaComponent(StringBuilder builder) {
      builder.append("Java/").append(System.getProperty("java.version"));
   }

   static void buildOsComment(StringBuilder builder) {
      builder.append(" (").append(System.getProperty("os.name")).append("; ").append(System.getProperty("os.version")).append("; ").append(System.getProperty("os.arch")).append(")");
   }

   static Properties loadRuntimeVersion() {
      return loadVersionResource("vapi_runtime_version.properties");
   }

   static Properties loadSdkVersion() {
      return loadVersionResource("vapi_sdk_version.properties");
   }

   static Properties loadVersionResource(String resourceName) {
      ClassLoader runtimeLoader = VersionUtil.class.getClassLoader();

      try {
         InputStream inStream = runtimeLoader.getResourceAsStream(resourceName);
         Throwable var3 = null;

         Properties var5;
         try {
            Properties versionProps;
            if (inStream == null) {
               versionProps = null;
               return versionProps;
            }

            versionProps = new Properties();
            versionProps.load(inStream);
            var5 = versionProps;
         } catch (Throwable var16) {
            var3 = var16;
            throw var16;
         } finally {
            if (inStream != null) {
               if (var3 != null) {
                  try {
                     inStream.close();
                  } catch (Throwable var15) {
                     var3.addSuppressed(var15);
                  }
               } else {
                  inStream.close();
               }
            }

         }

         return var5;
      } catch (IllegalArgumentException | IOException var18) {
         LOGGER.debug((String)"Failed to load content of version info resource ", (Throwable)var18);
         return null;
      }
   }
}
