package com.rsa.names._2010._04.std_prof.saml2_;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "AttributeNames",
   namespace = "http://www.rsa.com/names/2010/04/std-prof/SAML2.0"
)
@XmlEnum
public enum AttributeNames {
   @XmlEnumValue("http://rsa.com/schemas/attr-names/2009/01/GroupIdentity")
   HTTP_RSA_COM_SCHEMAS_ATTR_NAMES_2009_01_GROUP_IDENTITY("http://rsa.com/schemas/attr-names/2009/01/GroupIdentity"),
   @XmlEnumValue("http://vmware.com/schemas/attr-names/2011/07/isSolution")
   HTTP_VMWARE_COM_SCHEMAS_ATTR_NAMES_2011_07_IS_SOLUTION("http://vmware.com/schemas/attr-names/2011/07/isSolution"),
   @XmlEnumValue("http://schemas.xmlsoap.org/ws/2005/05/identity/claims/givenname")
   HTTP_SCHEMAS_XMLSOAP_ORG_WS_2005_05_IDENTITY_CLAIMS_GIVENNAME("http://schemas.xmlsoap.org/ws/2005/05/identity/claims/givenname"),
   @XmlEnumValue("http://schemas.xmlsoap.org/ws/2005/05/identity/claims/surname")
   HTTP_SCHEMAS_XMLSOAP_ORG_WS_2005_05_IDENTITY_CLAIMS_SURNAME("http://schemas.xmlsoap.org/ws/2005/05/identity/claims/surname");

   private final String value;

   private AttributeNames(String v) {
      this.value = v;
   }

   public String value() {
      return this.value;
   }

   public static AttributeNames fromValue(String v) {
      AttributeNames[] arr$ = values();
      int len$ = arr$.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         AttributeNames c = arr$[i$];
         if (c.value.equals(v)) {
            return c;
         }
      }

      throw new IllegalArgumentException(v);
   }
}
