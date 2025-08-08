package com.vmware.vapi.internal.protocol.common.http;

import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.net.URLCodec;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UrlUtil {
   private static final Logger LOGGER = LoggerFactory.getLogger(UrlUtil.class);
   private static final String URI_PATH_SEPARATOR = "/";
   private static final Pattern pattern = Pattern.compile("\\{(.+?)\\}");
   private final URLCodec urlCodec = new URLCodec();

   public String replacePathVariables(String template, Map<String, String> vars) {
      LOGGER.trace((String)"Replace path variables called: template={}, vars={}", (Object)template, (Object)vars);
      Matcher matcher = pattern.matcher(template);
      StringBuilder builder = new StringBuilder();
      int parseIx = 0;

      while(matcher.find()) {
         String key = matcher.group().substring(1, matcher.group().length() - 1);
         String val = (String)vars.get(key);
         LOGGER.trace((String)"Found template key: {}", (Object)key);
         if (val == null) {
            LOGGER.trace((String)"No value specified for key '{}', skipping replace.", (Object)key);
         } else {
            LOGGER.trace((String)"Replacing key '{}' with value '{}'", (Object)key, (Object)val);
            builder.append(template.substring(parseIx, matcher.start()));
            builder.append(val);
            parseIx = matcher.end();
         }
      }

      if (parseIx < template.length() - 1) {
         builder.append(template.substring(parseIx));
      }

      return builder.toString();
   }

   public String joinUrls(String baseUrl, String... paths) {
      if (baseUrl == null) {
         baseUrl = "";
      }

      StringBuilder result = new StringBuilder();
      result.append(StringUtils.stripEnd(baseUrl, "/"));
      String[] arr$ = paths;
      int len$ = paths.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         String path = arr$[i$];
         result.append("/");
         result.append(StringUtils.strip(path, "/"));
      }

      return result.toString();
   }

   public String encodeUrlPath(String path) {
      try {
         return this.urlCodec.encode(path);
      } catch (EncoderException var3) {
         throw new IllegalArgumentException(var3);
      }
   }

   public String encodeQuery(Map<String, String> params) {
      StringBuilder resultBuilder = new StringBuilder();
      Iterator iter = params.entrySet().iterator();

      while(iter.hasNext()) {
         Entry<String, String> param = (Entry)iter.next();
         String key = (String)param.getKey();
         String value = (String)param.getValue();
         Validate.notNull(key);
         resultBuilder.append(this.encodeUrlPath(key));
         if (value != null) {
            resultBuilder.append("=").append(this.encodeUrlPath(value));
         }

         if (iter.hasNext()) {
            resultBuilder.append("&");
         }
      }

      return resultBuilder.toString();
   }
}
