package com.vmware.content.library.item;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class TransferStatus extends ApiEnumeration<TransferStatus> {
   public static final TransferStatus WAITING_FOR_TRANSFER = new TransferStatus("WAITING_FOR_TRANSFER");
   public static final TransferStatus TRANSFERRING = new TransferStatus("TRANSFERRING");
   public static final TransferStatus READY = new TransferStatus("READY");
   public static final TransferStatus VALIDATING = new TransferStatus("VALIDATING");
   public static final TransferStatus ERROR = new TransferStatus("ERROR");
   private static final long serialVersionUID = 1L;
   private static final TransferStatus[] $VALUES;
   private static final Map<String, TransferStatus> $NAME_TO_VALUE_MAP;

   private TransferStatus() {
      super(TransferStatus.Values._UNKNOWN.name());
   }

   private TransferStatus(String name) {
      super(name);
   }

   public static TransferStatus[] values() {
      return (TransferStatus[])$VALUES.clone();
   }

   public static TransferStatus valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         TransferStatus predefined = (TransferStatus)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new TransferStatus(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == TransferStatus.Values._UNKNOWN;
   }

   public TransferStatus.Values getEnumValue() {
      try {
         return TransferStatus.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return TransferStatus.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new TransferStatus[]{WAITING_FOR_TRANSFER, TRANSFERRING, READY, VALIDATING, ERROR};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      WAITING_FOR_TRANSFER,
      TRANSFERRING,
      READY,
      VALIDATING,
      ERROR,
      _UNKNOWN;
   }
}
