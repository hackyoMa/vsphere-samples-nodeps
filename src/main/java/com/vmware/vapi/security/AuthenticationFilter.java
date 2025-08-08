package com.vmware.vapi.security;

import com.vmware.vapi.ErrorValueFactory;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.DecoratorApiProvider;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ErrorDefinition;
import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.internal.security.SecurityUtil;
import com.vmware.vapi.provider.introspection.ErrorAugmentingFilter;
import com.vmware.vapi.std.StandardDataFactory;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AuthenticationFilter extends DecoratorApiProvider {
   private static final String PACKAGE_DELIMITER = ".";
   private static Logger logger = LoggerFactory.getLogger(AuthenticationFilter.class);
   private static final AuthenticationHandler NO_AUTHN_HANDLER = new AuthenticationFilter.NoAuthnHandler();
   private static final AuthenticationConfig.AuthnScheme NO_AUTHN_SCHEME = AuthenticationConfig.AuthnScheme.getNoAuthenticationScheme();
   static final Set<ErrorDefinition> AUTHN_FILTER_ERROR_DEFS = Collections.singleton(StandardDataFactory.createStandardErrorDefinition("com.vmware.vapi.std.errors.unauthenticated"));
   private final Map<String, List<AuthenticationConfig.AuthnScheme>> ifaceRulesTable;
   private final Map<String, List<AuthenticationConfig.AuthnScheme>> packageRulesTable;
   private final Map<String, List<AuthenticationConfig.AuthnScheme>> operationRulesTable;
   private final List<AuthenticationHandler> authnHandlers;

   public AuthenticationFilter(ApiProvider decoratedProvider, AuthenticationConfig authnConfig, List<AuthenticationHandler> authnHandlers) {
      super(new ErrorAugmentingFilter(decoratedProvider, AUTHN_FILTER_ERROR_DEFS));
      Validate.notNull(authnConfig);
      Validate.notNull(authnHandlers);
      this.ifaceRulesTable = Collections.unmodifiableMap(authnConfig.getIFaceAuthenticationRules());
      this.packageRulesTable = Collections.unmodifiableMap(authnConfig.getPackageAuthenticationRules());
      this.operationRulesTable = Collections.unmodifiableMap(authnConfig.getOperationAuthenticationRules());
      this.authnHandlers = Collections.unmodifiableList(authnHandlers);
   }

   public void invoke(final String serviceId, final String operationId, final DataValue input, final ExecutionContext ctx, final AsyncHandle<MethodResult> asyncHandle) {
      MethodIdentifier method = new MethodIdentifier(new InterfaceIdentifier(serviceId), operationId);
      final ErrorValue notAuthenticatedError = ErrorValueFactory.buildErrorValue("com.vmware.vapi.std.errors.unauthenticated", MessageFactory.getMessage("vapi.method.authentication.required"));
      List<AuthenticationConfig.AuthnScheme> requiredAuthnSchemes = this.getMethodAuthnScheme(method);
      final ExecutionContext.SecurityContext secCtx = ctx.retrieveSecurityContext();
      AuthenticationConfig.AuthnScheme userScheme = this.extractWireScheme(secCtx);
      boolean userSchemeIsNoAuth = NO_AUTHN_SCHEME == userScheme;
      boolean noAuthnIsAllowed = this.isSchemeAllowed(requiredAuthnSchemes, NO_AUTHN_SCHEME);
      boolean userSchemeNotAllowed = !this.isSchemeAllowed(requiredAuthnSchemes, userScheme);
      if (userSchemeIsNoAuth && noAuthnIsAllowed) {
         this.decoratedProvider.invoke(serviceId, operationId, input, ctx, asyncHandle);
      } else if (userSchemeNotAllowed && noAuthnIsAllowed) {
         if (secCtx != null && logger.isDebugEnabled()) {
            logger.debug("Unexpected scheme found '" + userScheme + "' for a method '" + method.getFullyQualifiedName() + "' that allows 'NoAuthentication'");
         }

         this.decoratedProvider.invoke(serviceId, operationId, input, new ExecutionContext(ctx.retrieveApplicationData(), (ExecutionContext.SecurityContext)null), asyncHandle);
      } else if (userSchemeNotAllowed) {
         if (logger.isDebugEnabled()) {
            logger.debug("Ivalid authentication for method: " + serviceId + "." + operationId);
         }

         asyncHandle.setResult(MethodResult.newErrorResult(notAuthenticatedError));
      } else {
         AuthenticationHandler authnHandler = this.findHandler(secCtx);
         if (authnHandler == null) {
            asyncHandle.setResult(MethodResult.newErrorResult(notAuthenticatedError));
         } else {
            authnHandler.authenticate(secCtx, new AsyncHandle<AuthenticationHandler.AuthenticationResult>() {
               public void updateProgress(DataValue progress) {
               }

               public void setResult(AuthenticationHandler.AuthenticationResult result) {
                  ExecutionContext.SecurityContext authnSecCtx = secCtx;
                  if (result != null && result.getSecurityContext() != null) {
                     authnSecCtx = result.getSecurityContext();
                  }

                  AuthenticationFilter.this.decoratedProvider.invoke(serviceId, operationId, input, new ExecutionContext(ctx.retrieveApplicationData(), AuthenticationFilter.this.new SecurityContextImpl(authnSecCtx, result)), asyncHandle);
               }

               public void setError(RuntimeException error) {
                  AuthenticationFilter.logger.info((String)"Not successful authentication", (Throwable)error);
                  asyncHandle.setResult(MethodResult.newErrorResult(notAuthenticatedError));
               }
            });
         }
      }
   }

   private AuthenticationHandler findHandler(ExecutionContext.SecurityContext ctx) {
      if (ctx == null) {
         return null;
      } else {
         Object schemeIdObject = ctx.getProperty("authn_scheme_id");
         String schemeId = (String)SecurityUtil.narrowType(schemeIdObject, String.class);
         if (schemeId == null) {
            schemeId = "com.vmware.vapi.std.security.no_authentication";
         }

         Iterator i$ = this.authnHandlers.iterator();

         AuthenticationHandler handler;
         do {
            if (!i$.hasNext()) {
               if (NO_AUTHN_HANDLER.supportedAuthenticationSchemes().contains(schemeId)) {
                  return NO_AUTHN_HANDLER;
               }

               return null;
            }

            handler = (AuthenticationHandler)i$.next();
         } while(!handler.supportedAuthenticationSchemes().contains(schemeId));

         return handler;
      }
   }

   private List<AuthenticationConfig.AuthnScheme> getMethodAuthnScheme(MethodIdentifier method) {
      List<AuthenticationConfig.AuthnScheme> requiredSchemesList = (List)this.operationRulesTable.get(method.getFullyQualifiedName());
      if (requiredSchemesList != null) {
         return requiredSchemesList;
      } else {
         String ifaceName = method.getInterfaceIdentifier().getName();
         requiredSchemesList = (List)this.ifaceRulesTable.get(ifaceName);
         if (requiredSchemesList != null) {
            return requiredSchemesList;
         } else {
            String closestPackage = this.findClosestPackage(ifaceName, this.packageRulesTable.keySet());
            requiredSchemesList = (List)this.packageRulesTable.get(closestPackage);
            if (requiredSchemesList == null) {
               requiredSchemesList = Arrays.asList(NO_AUTHN_SCHEME);
            }

            return requiredSchemesList;
         }
      }
   }

   private boolean isSchemeAllowed(List<AuthenticationConfig.AuthnScheme> allowedList, AuthenticationConfig.AuthnScheme userScheme) {
      Iterator i$ = allowedList.iterator();

      AuthenticationConfig.AuthnScheme scheme;
      do {
         if (!i$.hasNext()) {
            return false;
         }

         scheme = (AuthenticationConfig.AuthnScheme)i$.next();
      } while(!scheme.isAllowed(userScheme));

      return true;
   }

   private AuthenticationConfig.AuthnScheme extractWireScheme(ExecutionContext.SecurityContext ctx) {
      AuthenticationConfig.AuthnScheme wireScheme;
      if (ctx == null) {
         wireScheme = AuthenticationConfig.AuthnScheme.getNoAuthenticationScheme();
      } else {
         Object schemeIdObject = ctx.getProperty("authn_scheme_id");
         String schemeId = (String)SecurityUtil.narrowType(schemeIdObject, String.class);
         if (schemeId == null) {
            logger.debug("Invalid scheme id (assuming no authn scheme): " + schemeIdObject);
            wireScheme = AuthenticationConfig.AuthnScheme.getNoAuthenticationScheme();
         } else {
            wireScheme = new AuthenticationConfig.AuthnScheme(Collections.singletonList(schemeId));
         }
      }

      return wireScheme;
   }

   private String findClosestPackage(String invocationPackage, Set<String> registergedPackages) {
      String result = "";
      Iterator i$ = registergedPackages.iterator();

      while(i$.hasNext()) {
         String packageName = (String)i$.next();
         if (this.startsWith(invocationPackage, packageName) && packageName.length() > result.length()) {
            result = packageName;
         }
      }

      return result;
   }

   private boolean startsWith(String invocationPackage, String rulePackage) {
      if (invocationPackage.equals(rulePackage)) {
         return true;
      } else {
         return invocationPackage.startsWith(rulePackage + ".");
      }
   }

   private static final class NoAuthnHandler implements AuthenticationHandler {
      private NoAuthnHandler() {
      }

      public void authenticate(ExecutionContext.SecurityContext ctx, AsyncHandle<AuthenticationHandler.AuthenticationResult> asyncHandle) {
         asyncHandle.setResult(null);
      }

      public List<String> supportedAuthenticationSchemes() {
         return Collections.singletonList("com.vmware.vapi.std.security.no_authentication");
      }

      // $FF: synthetic method
      NoAuthnHandler(Object x0) {
         this();
      }
   }

   private final class SecurityContextImpl implements ExecutionContext.SecurityContext {
      private final Map<String, Object> ctxData;

      private SecurityContextImpl(ExecutionContext.SecurityContext ctx, AuthenticationHandler.AuthenticationResult result) {
         this.ctxData = new HashMap(ctx.getAllProperties());
         this.ctxData.put("authn_data_id", result);
      }

      public Object getProperty(String key) {
         return this.ctxData.get(key);
      }

      public Map<String, Object> getAllProperties() {
         return Collections.unmodifiableMap(this.ctxData);
      }

      // $FF: synthetic method
      SecurityContextImpl(ExecutionContext.SecurityContext x1, AuthenticationHandler.AuthenticationResult x2, Object x3) {
         this(x1, x2);
      }
   }
}
