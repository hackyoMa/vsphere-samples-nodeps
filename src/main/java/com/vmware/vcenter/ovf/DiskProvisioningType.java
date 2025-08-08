package com.vmware.vcenter.ovf;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class DiskProvisioningType extends ApiEnumeration<DiskProvisioningType> {
   public static final DiskProvisioningType thin = new DiskProvisioningType("thin");
   public static final DiskProvisioningType thick = new DiskProvisioningType("thick");
   public static final DiskProvisioningType eagerZeroedThick = new DiskProvisioningType("eagerZeroedThick");
   private static final long serialVersionUID = 1L;
   private static final DiskProvisioningType[] $VALUES;
   private static final Map<String, DiskProvisioningType> $NAME_TO_VALUE_MAP;

   private DiskProvisioningType() {
      super(DiskProvisioningType.Values._UNKNOWN.name());
   }

   private DiskProvisioningType(String name) {
      super(name);
   }

   public static DiskProvisioningType[] values() {
      return (DiskProvisioningType[])$VALUES.clone();
   }

   public static DiskProvisioningType valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         DiskProvisioningType predefined = (DiskProvisioningType)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new DiskProvisioningType(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == DiskProvisioningType.Values._UNKNOWN;
   }

   public DiskProvisioningType.Values getEnumValue() {
      try {
         return DiskProvisioningType.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return DiskProvisioningType.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new DiskProvisioningType[]{thin, thick, eagerZeroedThick};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      thin,
      thick,
      eagerZeroedThick,
      _UNKNOWN;
   }
}
