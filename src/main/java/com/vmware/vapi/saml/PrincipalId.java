package com.vmware.vapi.saml;

import com.vmware.vapi.internal.saml.ValidateUtil;
import java.util.Arrays;

public final class PrincipalId {
   private final String _name;
   private final String _domain;

   public PrincipalId(String name, String domain) {
      ValidateUtil.validateNotEmpty(name, "name");
      ValidateUtil.validateNotEmpty(domain, "domain");
      this._name = name;
      this._domain = domain;
   }

   public String getName() {
      return this._name;
   }

   public String getDomain() {
      return this._domain;
   }

   public boolean equals(Object obj) {
      if (obj == this) {
         return true;
      } else if (obj == null) {
         return false;
      } else if (!obj.getClass().equals(PrincipalId.class)) {
         return false;
      } else {
         PrincipalId other = (PrincipalId)obj;
         return this._name.equals(other._name) && this._domain.toLowerCase().equals(other._domain.toLowerCase());
      }
   }

   public int hashCode() {
      return Arrays.hashCode(new Object[]{this._name, this._domain.toLowerCase()});
   }

   public String toString() {
      return String.format("{Name: %s, Domain: %s}", this.getName(), this.getDomain());
   }
}
