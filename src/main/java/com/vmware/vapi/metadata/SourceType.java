package com.vmware.vapi.metadata;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class SourceType extends ApiEnumeration<SourceType> {
   public static final SourceType FILE = new SourceType("FILE");
   public static final SourceType REMOTE = new SourceType("REMOTE");
   private static final long serialVersionUID = 1L;
   private static final SourceType[] $VALUES;
   private static final Map<String, SourceType> $NAME_TO_VALUE_MAP;

   private SourceType() {
      super(SourceType.Values._UNKNOWN.name());
   }

   private SourceType(String name) {
      super(name);
   }

   public static SourceType[] values() {
      return (SourceType[])$VALUES.clone();
   }

   public static SourceType valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         SourceType predefined = (SourceType)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new SourceType(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == SourceType.Values._UNKNOWN;
   }

   public SourceType.Values getEnumValue() {
      try {
         return SourceType.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return SourceType.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new SourceType[]{FILE, REMOTE};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      FILE,
      REMOTE,
      _UNKNOWN;
   }
}
