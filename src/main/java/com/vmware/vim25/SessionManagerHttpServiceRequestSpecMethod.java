package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "SessionManagerHttpServiceRequestSpecMethod"
)
@XmlEnum
public enum SessionManagerHttpServiceRequestSpecMethod {
   @XmlEnumValue("httpOptions")
   HTTP_OPTIONS("httpOptions"),
   @XmlEnumValue("httpGet")
   HTTP_GET("httpGet"),
   @XmlEnumValue("httpHead")
   HTTP_HEAD("httpHead"),
   @XmlEnumValue("httpPost")
   HTTP_POST("httpPost"),
   @XmlEnumValue("httpPut")
   HTTP_PUT("httpPut"),
   @XmlEnumValue("httpDelete")
   HTTP_DELETE("httpDelete"),
   @XmlEnumValue("httpTrace")
   HTTP_TRACE("httpTrace"),
   @XmlEnumValue("httpConnect")
   HTTP_CONNECT("httpConnect");

   private final String value;

   private SessionManagerHttpServiceRequestSpecMethod(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static SessionManagerHttpServiceRequestSpecMethod fromValue(String var0) {
      SessionManagerHttpServiceRequestSpecMethod[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         SessionManagerHttpServiceRequestSpecMethod var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
