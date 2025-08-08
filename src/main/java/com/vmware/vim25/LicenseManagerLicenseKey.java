package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "LicenseManagerLicenseKey"
)
@XmlEnum
public enum LicenseManagerLicenseKey {
   @XmlEnumValue("esxFull")
   ESX_FULL("esxFull"),
   @XmlEnumValue("esxVmtn")
   ESX_VMTN("esxVmtn"),
   @XmlEnumValue("esxExpress")
   ESX_EXPRESS("esxExpress"),
   @XmlEnumValue("san")
   SAN("san"),
   @XmlEnumValue("iscsi")
   ISCSI("iscsi"),
   @XmlEnumValue("nas")
   NAS("nas"),
   @XmlEnumValue("vsmp")
   VSMP("vsmp"),
   @XmlEnumValue("backup")
   BACKUP("backup"),
   @XmlEnumValue("vc")
   VC("vc"),
   @XmlEnumValue("vcExpress")
   VC_EXPRESS("vcExpress"),
   @XmlEnumValue("esxHost")
   ESX_HOST("esxHost"),
   @XmlEnumValue("gsxHost")
   GSX_HOST("gsxHost"),
   @XmlEnumValue("serverHost")
   SERVER_HOST("serverHost"),
   @XmlEnumValue("drsPower")
   DRS_POWER("drsPower"),
   @XmlEnumValue("vmotion")
   VMOTION("vmotion"),
   @XmlEnumValue("drs")
   DRS("drs"),
   @XmlEnumValue("das")
   DAS("das");

   private final String value;

   private LicenseManagerLicenseKey(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static LicenseManagerLicenseKey fromValue(String var0) {
      LicenseManagerLicenseKey[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         LicenseManagerLicenseKey var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
