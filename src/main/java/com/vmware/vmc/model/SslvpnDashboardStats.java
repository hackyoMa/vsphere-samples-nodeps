package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class SslvpnDashboardStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<DashboardStat> activeClients;
   private List<DashboardStat> sslvpnBytesIn;
   private List<DashboardStat> authFailures;
   private List<DashboardStat> sessionsCreated;
   private List<DashboardStat> sslvpnBytesOut;
   protected final StructValue __dynamicStructureFields;

   public SslvpnDashboardStats() {
      this(createEmptyStructValue());
   }

   protected SslvpnDashboardStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<DashboardStat> getActiveClients() {
      return this.activeClients;
   }

   public void setActiveClients(List<DashboardStat> activeClients) {
      this.activeClients = activeClients;
   }

   public List<DashboardStat> getSslvpnBytesIn() {
      return this.sslvpnBytesIn;
   }

   public void setSslvpnBytesIn(List<DashboardStat> sslvpnBytesIn) {
      this.sslvpnBytesIn = sslvpnBytesIn;
   }

   public List<DashboardStat> getAuthFailures() {
      return this.authFailures;
   }

   public void setAuthFailures(List<DashboardStat> authFailures) {
      this.authFailures = authFailures;
   }

   public List<DashboardStat> getSessionsCreated() {
      return this.sessionsCreated;
   }

   public void setSessionsCreated(List<DashboardStat> sessionsCreated) {
      this.sessionsCreated = sessionsCreated;
   }

   public List<DashboardStat> getSslvpnBytesOut() {
      return this.sslvpnBytesOut;
   }

   public void setSslvpnBytesOut(List<DashboardStat> sslvpnBytesOut) {
      this.sslvpnBytesOut = sslvpnBytesOut;
   }

   public StructType _getType() {
      return StructDefinitions.sslvpnDashboardStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("activeClients", BindingsUtil.toDataValue(this.activeClients, this._getType().getField("activeClients")));
      structValue.setField("sslvpnBytesIn", BindingsUtil.toDataValue(this.sslvpnBytesIn, this._getType().getField("sslvpnBytesIn")));
      structValue.setField("authFailures", BindingsUtil.toDataValue(this.authFailures, this._getType().getField("authFailures")));
      structValue.setField("sessionsCreated", BindingsUtil.toDataValue(this.sessionsCreated, this._getType().getField("sessionsCreated")));
      structValue.setField("sslvpnBytesOut", BindingsUtil.toDataValue(this.sslvpnBytesOut, this._getType().getField("sslvpnBytesOut")));
   }

   public void _validate() {
      this._getType().validate(this._getDataValue());
   }

   public boolean equals(Object obj) {
      return BindingsUtil.areEqual(this, obj);
   }

   public int hashCode() {
      return BindingsUtil.computeHashCode(this);
   }

   public String toString() {
      return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
   }

   public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
      return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
   }

   public <T extends Structure> T _convertTo(Class<T> clazz) {
      return BindingsUtil.convertTo(this, clazz);
   }

   public void _setDynamicField(String fieldName, DataValue fieldValue) {
      if (this._getType().getFieldNames().contains(fieldName)) {
         throw new BindingsException("The structure contains static field with name " + fieldName);
      } else {
         this.__dynamicStructureFields.setField(fieldName, fieldValue);
      }
   }

   public DataValue _getDynamicField(String fieldName) {
      if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
         throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
      } else {
         return this.__dynamicStructureFields.getField(fieldName);
      }
   }

   public Set<String> _getDynamicFieldNames() {
      return this.__dynamicStructureFields.getFieldNames();
   }

   public static StructType _getClassType() {
      return StructDefinitions.sslvpnDashboardStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SslvpnDashboardStats _newInstance(StructValue structValue) {
      return new SslvpnDashboardStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sslvpnDashboardStats.getName());
   }

   public static final class Builder {
      private List<DashboardStat> activeClients;
      private List<DashboardStat> sslvpnBytesIn;
      private List<DashboardStat> authFailures;
      private List<DashboardStat> sessionsCreated;
      private List<DashboardStat> sslvpnBytesOut;

      public SslvpnDashboardStats.Builder setActiveClients(List<DashboardStat> activeClients) {
         this.activeClients = activeClients;
         return this;
      }

      public SslvpnDashboardStats.Builder setSslvpnBytesIn(List<DashboardStat> sslvpnBytesIn) {
         this.sslvpnBytesIn = sslvpnBytesIn;
         return this;
      }

      public SslvpnDashboardStats.Builder setAuthFailures(List<DashboardStat> authFailures) {
         this.authFailures = authFailures;
         return this;
      }

      public SslvpnDashboardStats.Builder setSessionsCreated(List<DashboardStat> sessionsCreated) {
         this.sessionsCreated = sessionsCreated;
         return this;
      }

      public SslvpnDashboardStats.Builder setSslvpnBytesOut(List<DashboardStat> sslvpnBytesOut) {
         this.sslvpnBytesOut = sslvpnBytesOut;
         return this;
      }

      public SslvpnDashboardStats build() {
         SslvpnDashboardStats result = new SslvpnDashboardStats();
         result.setActiveClients(this.activeClients);
         result.setSslvpnBytesIn(this.sslvpnBytesIn);
         result.setAuthFailures(this.authFailures);
         result.setSessionsCreated(this.sessionsCreated);
         result.setSslvpnBytesOut(this.sslvpnBytesOut);
         return result;
      }
   }
}
