package com.vmware.vcenter.vm;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class GuestOSFamily extends ApiEnumeration<GuestOSFamily> {
   public static final GuestOSFamily WINDOWS = new GuestOSFamily("WINDOWS");
   public static final GuestOSFamily LINUX = new GuestOSFamily("LINUX");
   public static final GuestOSFamily NETWARE = new GuestOSFamily("NETWARE");
   public static final GuestOSFamily SOLARIS = new GuestOSFamily("SOLARIS");
   public static final GuestOSFamily DARWIN = new GuestOSFamily("DARWIN");
   public static final GuestOSFamily OTHER = new GuestOSFamily("OTHER");
   private static final long serialVersionUID = 1L;
   private static final GuestOSFamily[] $VALUES;
   private static final Map<String, GuestOSFamily> $NAME_TO_VALUE_MAP;

   private GuestOSFamily() {
      super(GuestOSFamily.Values._UNKNOWN.name());
   }

   private GuestOSFamily(String name) {
      super(name);
   }

   public static GuestOSFamily[] values() {
      return (GuestOSFamily[])$VALUES.clone();
   }

   public static GuestOSFamily valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         GuestOSFamily predefined = (GuestOSFamily)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new GuestOSFamily(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == GuestOSFamily.Values._UNKNOWN;
   }

   public GuestOSFamily.Values getEnumValue() {
      try {
         return GuestOSFamily.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return GuestOSFamily.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new GuestOSFamily[]{WINDOWS, LINUX, NETWARE, SOLARIS, DARWIN, OTHER};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      WINDOWS,
      LINUX,
      NETWARE,
      SOLARIS,
      DARWIN,
      OTHER,
      _UNKNOWN;
   }
}
