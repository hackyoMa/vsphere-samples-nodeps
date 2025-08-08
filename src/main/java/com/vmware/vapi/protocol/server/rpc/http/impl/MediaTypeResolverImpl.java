package com.vmware.vapi.protocol.server.rpc.http.impl;

import com.vmware.vapi.protocol.server.rpc.RequestReceiver;
import com.vmware.vapi.protocol.server.rpc.http.MediaTypeResolver;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;

public final class MediaTypeResolverImpl implements MediaTypeResolver {
   private final Map<String, RequestReceiver> mediaTypeToHandler;

   public static MediaTypeResolver newJsonResolver(RequestReceiver jsonHandler) {
      Validate.notNull(jsonHandler);
      Map<String, RequestReceiver> m = new HashMap();
      m.put("application/json", jsonHandler);
      return new MediaTypeResolverImpl(m);
   }

   public MediaTypeResolverImpl(Map<String, RequestReceiver> mediaTypeToHandler) {
      Validate.notNull(mediaTypeToHandler);
      Iterator i$ = mediaTypeToHandler.entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, RequestReceiver> e = (Entry)i$.next();
         Validate.notEmpty((String)e.getKey());
         Validate.notNull(e.getValue());
      }

      this.mediaTypeToHandler = Collections.unmodifiableMap(mediaTypeToHandler);
   }

   public RequestReceiver getHandler(String mediaType) {
      Validate.notNull(mediaType);
      return (RequestReceiver)this.mediaTypeToHandler.get(mediaType);
   }
}
