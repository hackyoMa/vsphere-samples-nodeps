package com.vmware.content;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ConfigurationModel implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Boolean automaticSyncEnabled;
   private Long automaticSyncStartHour;
   private Long automaticSyncStopHour;
   private Long maximumConcurrentItemSyncs;
   protected final StructValue __dynamicStructureFields;

   public ConfigurationModel() {
      this(createEmptyStructValue());
   }

   protected ConfigurationModel(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Boolean getAutomaticSyncEnabled() {
      return this.automaticSyncEnabled;
   }

   public void setAutomaticSyncEnabled(Boolean automaticSyncEnabled) {
      this.automaticSyncEnabled = automaticSyncEnabled;
   }

   public Long getAutomaticSyncStartHour() {
      return this.automaticSyncStartHour;
   }

   public void setAutomaticSyncStartHour(Long automaticSyncStartHour) {
      this.automaticSyncStartHour = automaticSyncStartHour;
   }

   public Long getAutomaticSyncStopHour() {
      return this.automaticSyncStopHour;
   }

   public void setAutomaticSyncStopHour(Long automaticSyncStopHour) {
      this.automaticSyncStopHour = automaticSyncStopHour;
   }

   public Long getMaximumConcurrentItemSyncs() {
      return this.maximumConcurrentItemSyncs;
   }

   public void setMaximumConcurrentItemSyncs(Long maximumConcurrentItemSyncs) {
      this.maximumConcurrentItemSyncs = maximumConcurrentItemSyncs;
   }

   public StructType _getType() {
      return StructDefinitions.configurationModel;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("automatic_sync_enabled", BindingsUtil.toDataValue(this.automaticSyncEnabled, this._getType().getField("automatic_sync_enabled")));
      structValue.setField("automatic_sync_start_hour", BindingsUtil.toDataValue(this.automaticSyncStartHour, this._getType().getField("automatic_sync_start_hour")));
      structValue.setField("automatic_sync_stop_hour", BindingsUtil.toDataValue(this.automaticSyncStopHour, this._getType().getField("automatic_sync_stop_hour")));
      structValue.setField("maximum_concurrent_item_syncs", BindingsUtil.toDataValue(this.maximumConcurrentItemSyncs, this._getType().getField("maximum_concurrent_item_syncs")));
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
      return StructDefinitions.configurationModel;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ConfigurationModel _newInstance(StructValue structValue) {
      return new ConfigurationModel(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.configurationModel.getName());
   }

   public static final class Builder {
      private Boolean automaticSyncEnabled;
      private Long automaticSyncStartHour;
      private Long automaticSyncStopHour;
      private Long maximumConcurrentItemSyncs;

      public ConfigurationModel.Builder setAutomaticSyncEnabled(Boolean automaticSyncEnabled) {
         this.automaticSyncEnabled = automaticSyncEnabled;
         return this;
      }

      public ConfigurationModel.Builder setAutomaticSyncStartHour(Long automaticSyncStartHour) {
         this.automaticSyncStartHour = automaticSyncStartHour;
         return this;
      }

      public ConfigurationModel.Builder setAutomaticSyncStopHour(Long automaticSyncStopHour) {
         this.automaticSyncStopHour = automaticSyncStopHour;
         return this;
      }

      public ConfigurationModel.Builder setMaximumConcurrentItemSyncs(Long maximumConcurrentItemSyncs) {
         this.maximumConcurrentItemSyncs = maximumConcurrentItemSyncs;
         return this;
      }

      public ConfigurationModel build() {
         ConfigurationModel result = new ConfigurationModel();
         result.setAutomaticSyncEnabled(this.automaticSyncEnabled);
         result.setAutomaticSyncStartHour(this.automaticSyncStartHour);
         result.setAutomaticSyncStopHour(this.automaticSyncStopHour);
         result.setMaximumConcurrentItemSyncs(this.maximumConcurrentItemSyncs);
         return result;
      }
   }
}
