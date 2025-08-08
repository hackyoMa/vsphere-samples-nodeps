package vmware.samples.sso.soaphandlers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.xml.ws.handler.Handler;
import javax.xml.ws.handler.HandlerResolver;
import javax.xml.ws.handler.PortInfo;

public final class HeaderHandlerResolver implements HandlerResolver {
   private final List<Handler> handlerChain = new ArrayList();

   public List<Handler> getHandlerChain(PortInfo arg0) {
      return Collections.unmodifiableList(this.handlerChain);
   }

   public void addHandler(SSOHeaderHandler ssoHandler) {
      this.handlerChain.add(ssoHandler);
   }

   public void clearHandlerChain() {
      this.handlerChain.clear();
   }
}
