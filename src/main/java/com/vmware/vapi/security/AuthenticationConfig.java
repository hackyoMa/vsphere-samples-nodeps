package com.vmware.vapi.security;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.Validate;

public interface AuthenticationConfig {
   Map<String, List<AuthenticationConfig.AuthnScheme>> getPackageAuthenticationRules();

   Map<String, List<AuthenticationConfig.AuthnScheme>> getIFaceAuthenticationRules();

   Map<String, List<AuthenticationConfig.AuthnScheme>> getOperationAuthenticationRules();

   public static final class AuthnScheme {
      private static final AuthenticationConfig.AuthnScheme NO_AUTHN_SCHEME = new AuthenticationConfig.AuthnScheme(Collections.singletonList("com.vmware.vapi.std.security.no_authentication"));
      private final List<String> authnSchemeList;

      public AuthnScheme(List<String> authnSchemeList) {
         Validate.notNull(authnSchemeList);
         Validate.notEmpty((Collection)authnSchemeList);
         Validate.noNullElements((Collection)authnSchemeList);
         this.authnSchemeList = Collections.unmodifiableList(authnSchemeList);
      }

      public boolean isAllowed(AuthenticationConfig.AuthnScheme userScheme) {
         Validate.notNull(userScheme);
         Iterator i$ = this.authnSchemeList.iterator();

         while(i$.hasNext()) {
            String schemeId = (String)i$.next();
            Iterator i1$ = userScheme.authnSchemeList.iterator();

            while(i1$.hasNext()) {
               String userSchemeId = (String)i1$.next();
               if (schemeId.equalsIgnoreCase(userSchemeId)) {
                  return true;
               }
            }
         }

         return false;
      }

      public static AuthenticationConfig.AuthnScheme getNoAuthenticationScheme() {
         return NO_AUTHN_SCHEME;
      }

      public String toString() {
         StringBuilder sb = new StringBuilder();
         sb.append("AuthenticationScheme[");
         Iterator i$ = this.authnSchemeList.iterator();

         while(i$.hasNext()) {
            String scheme = (String)i$.next();
            sb.append(scheme).append(", ");
         }

         sb.delete(sb.length() - 2, sb.length());
         sb.append("]");
         return sb.toString();
      }

      public int hashCode() {
         return this.authnSchemeList.hashCode();
      }

      public boolean equals(Object obj) {
         if (this == obj) {
            return true;
         } else if (obj == null) {
            return false;
         } else if (this.getClass() != obj.getClass()) {
            return false;
         } else {
            AuthenticationConfig.AuthnScheme other = (AuthenticationConfig.AuthnScheme)obj;
            return this.authnSchemeList.equals(other.authnSchemeList);
         }
      }
   }
}
