package com.vmware.vapi.saml;

public final class SubjectNameId {
   private static final String _defaultFormat = "urn:oasis:names:tc:SAML:1.0:nameid-format:unspecified";
   private final String value;
   private final String format;

   public SubjectNameId(String value, String format) {
      assert value != null;

      if (format == null || format.isEmpty()) {
         format = "urn:oasis:names:tc:SAML:1.0:nameid-format:unspecified";
      }

      this.value = value;
      this.format = format;
   }

   public String getValue() {
      return this.value;
   }

   public String getFormat() {
      return this.format;
   }

   public String toString() {
      return String.format("SubjectNameId [value=%s, format=%s]", this.value, this.format);
   }
}
