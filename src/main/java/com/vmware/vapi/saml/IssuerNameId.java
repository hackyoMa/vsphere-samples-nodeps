package com.vmware.vapi.saml;

import com.vmware.vapi.internal.saml.ValidateUtil;

public final class IssuerNameId {
   private static final String _defaultFormat = "urn:oasis:names:tc:SAML:2.0:nameid-format:entity";
   private final String _value;
   private final String _format;

   public IssuerNameId(String value, String format) {
      ValidateUtil.validateNotEmpty(value, value);
      if (format == null || format.isEmpty()) {
         format = "urn:oasis:names:tc:SAML:2.0:nameid-format:entity";
      }

      this._value = value;
      this._format = format;
   }

   public String getValue() {
      return this._value;
   }

   public String getFormat() {
      return this._format;
   }

   public String toString() {
      return String.format("IssuerNameId [value=%s, format=%s]", this._value, this._format);
   }
}
