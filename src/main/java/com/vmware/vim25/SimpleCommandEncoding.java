package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "SimpleCommandEncoding"
)
@XmlEnum
public enum SimpleCommandEncoding {
   CSV,
   HEX,
   STRING;

   public String value() {
      return this.name();
   }

   public static SimpleCommandEncoding fromValue(String var0) {
      return valueOf(var0);
   }
}
