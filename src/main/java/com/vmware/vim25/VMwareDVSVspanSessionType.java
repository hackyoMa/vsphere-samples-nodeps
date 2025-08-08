package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VMwareDVSVspanSessionType"
)
@XmlEnum
public enum VMwareDVSVspanSessionType {
   @XmlEnumValue("mixedDestMirror")
   MIXED_DEST_MIRROR("mixedDestMirror"),
   @XmlEnumValue("dvPortMirror")
   DV_PORT_MIRROR("dvPortMirror"),
   @XmlEnumValue("remoteMirrorSource")
   REMOTE_MIRROR_SOURCE("remoteMirrorSource"),
   @XmlEnumValue("remoteMirrorDest")
   REMOTE_MIRROR_DEST("remoteMirrorDest"),
   @XmlEnumValue("encapsulatedRemoteMirrorSource")
   ENCAPSULATED_REMOTE_MIRROR_SOURCE("encapsulatedRemoteMirrorSource");

   private final String value;

   private VMwareDVSVspanSessionType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VMwareDVSVspanSessionType fromValue(String var0) {
      VMwareDVSVspanSessionType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VMwareDVSVspanSessionType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
