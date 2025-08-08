package com.vmware.vcenter.vm.hardware;

import com.vmware.vapi.bindings.ApiEnumeration;
import java.util.Map;

public final class ConnectionState extends ApiEnumeration<ConnectionState> {
   public static final ConnectionState CONNECTED = new ConnectionState("CONNECTED");
   public static final ConnectionState RECOVERABLE_ERROR = new ConnectionState("RECOVERABLE_ERROR");
   public static final ConnectionState UNRECOVERABLE_ERROR = new ConnectionState("UNRECOVERABLE_ERROR");
   public static final ConnectionState NOT_CONNECTED = new ConnectionState("NOT_CONNECTED");
   public static final ConnectionState UNKNOWN = new ConnectionState("UNKNOWN");
   private static final long serialVersionUID = 1L;
   private static final ConnectionState[] $VALUES;
   private static final Map<String, ConnectionState> $NAME_TO_VALUE_MAP;

   private ConnectionState() {
      super(ConnectionState.Values._UNKNOWN.name());
   }

   private ConnectionState(String name) {
      super(name);
   }

   public static ConnectionState[] values() {
      return (ConnectionState[])$VALUES.clone();
   }

   public static ConnectionState valueOf(String name) {
      if (name == null) {
         throw new NullPointerException();
      } else {
         ConnectionState predefined = (ConnectionState)$NAME_TO_VALUE_MAP.get(name);
         return predefined != null ? predefined : new ConnectionState(name);
      }
   }

   public boolean isUnknown() {
      return this.getEnumValue() == ConnectionState.Values._UNKNOWN;
   }

   public ConnectionState.Values getEnumValue() {
      try {
         return ConnectionState.Values.valueOf(this.name());
      } catch (IllegalArgumentException var2) {
         return ConnectionState.Values._UNKNOWN;
      }
   }

   private Object readResolve() {
      return valueOf(this.name());
   }

   static {
      $VALUES = new ConnectionState[]{CONNECTED, RECOVERABLE_ERROR, UNRECOVERABLE_ERROR, NOT_CONNECTED, UNKNOWN};
      $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
   }

   public static enum Values {
      CONNECTED,
      RECOVERABLE_ERROR,
      UNRECOVERABLE_ERROR,
      NOT_CONNECTED,
      UNKNOWN,
      _UNKNOWN;
   }
}
