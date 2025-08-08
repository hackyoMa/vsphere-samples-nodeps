package com.vmware.vmc.model;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class OfferType extends ApiEnumeration<OfferType> {
   public static final OfferType TERM = new OfferType("TERM");
   public static final OfferType ON_DEMAND = new OfferType("ON_DEMAND");
   private static final long serialVersionUID = 1L;
   private static final OfferType[] $VALUES;
   private static final Map<String, OfferType> $NAME_TO_VALUE_MAP;

   private OfferType() {
      super(OfferType.Values._UNKNOWN.name());
   }

   private OfferType(String name) {
      super(name);
   }

   public static OfferType[] values() {
      return (OfferType[])$VALUES.clone();
   }

   public static OfferType valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         OfferType predefined = (OfferType)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new OfferType(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == OfferType.Values._UNKNOWN;
   }

   public OfferType.Values getEnumValue() {
      try {
         return OfferType.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return OfferType.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new OfferType[]{TERM, ON_DEMAND};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      TERM,
      ON_DEMAND,
      _UNKNOWN;
   }
}
