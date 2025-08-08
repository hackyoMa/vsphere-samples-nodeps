package com.vmware.vcenter.vm.hardware;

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

public interface CpuTypes {
   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Long count;
      private Long coresPerSocket;
      private Boolean hotAddEnabled;
      private Boolean hotRemoveEnabled;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Long getCount() {
         return this.count;
      }

      public void setCount(Long count) {
         this.count = count;
      }

      public Long getCoresPerSocket() {
         return this.coresPerSocket;
      }

      public void setCoresPerSocket(Long coresPerSocket) {
         this.coresPerSocket = coresPerSocket;
      }

      public Boolean getHotAddEnabled() {
         return this.hotAddEnabled;
      }

      public void setHotAddEnabled(Boolean hotAddEnabled) {
         this.hotAddEnabled = hotAddEnabled;
      }

      public Boolean getHotRemoveEnabled() {
         return this.hotRemoveEnabled;
      }

      public void setHotRemoveEnabled(Boolean hotRemoveEnabled) {
         this.hotRemoveEnabled = hotRemoveEnabled;
      }

      public StructType _getType() {
         return CpuDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("count", BindingsUtil.toDataValue(this.count, this._getType().getField("count")));
         structValue.setField("cores_per_socket", BindingsUtil.toDataValue(this.coresPerSocket, this._getType().getField("cores_per_socket")));
         structValue.setField("hot_add_enabled", BindingsUtil.toDataValue(this.hotAddEnabled, this._getType().getField("hot_add_enabled")));
         structValue.setField("hot_remove_enabled", BindingsUtil.toDataValue(this.hotRemoveEnabled, this._getType().getField("hot_remove_enabled")));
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
         return CpuDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CpuTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new CpuTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CpuDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private Long count;
         private Long coresPerSocket;
         private Boolean hotAddEnabled;
         private Boolean hotRemoveEnabled;

         public CpuTypes.UpdateSpec.Builder setCount(Long count) {
            this.count = count;
            return this;
         }

         public CpuTypes.UpdateSpec.Builder setCoresPerSocket(Long coresPerSocket) {
            this.coresPerSocket = coresPerSocket;
            return this;
         }

         public CpuTypes.UpdateSpec.Builder setHotAddEnabled(Boolean hotAddEnabled) {
            this.hotAddEnabled = hotAddEnabled;
            return this;
         }

         public CpuTypes.UpdateSpec.Builder setHotRemoveEnabled(Boolean hotRemoveEnabled) {
            this.hotRemoveEnabled = hotRemoveEnabled;
            return this;
         }

         public CpuTypes.UpdateSpec build() {
            CpuTypes.UpdateSpec result = new CpuTypes.UpdateSpec();
            result.setCount(this.count);
            result.setCoresPerSocket(this.coresPerSocket);
            result.setHotAddEnabled(this.hotAddEnabled);
            result.setHotRemoveEnabled(this.hotRemoveEnabled);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private long count;
      private long coresPerSocket;
      private boolean hotAddEnabled;
      private boolean hotRemoveEnabled;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public long getCount() {
         return this.count;
      }

      public void setCount(long count) {
         this.count = count;
      }

      public long getCoresPerSocket() {
         return this.coresPerSocket;
      }

      public void setCoresPerSocket(long coresPerSocket) {
         this.coresPerSocket = coresPerSocket;
      }

      public boolean getHotAddEnabled() {
         return this.hotAddEnabled;
      }

      public void setHotAddEnabled(boolean hotAddEnabled) {
         this.hotAddEnabled = hotAddEnabled;
      }

      public boolean getHotRemoveEnabled() {
         return this.hotRemoveEnabled;
      }

      public void setHotRemoveEnabled(boolean hotRemoveEnabled) {
         this.hotRemoveEnabled = hotRemoveEnabled;
      }

      public StructType _getType() {
         return CpuDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("count", BindingsUtil.toDataValue(this.count, this._getType().getField("count")));
         structValue.setField("cores_per_socket", BindingsUtil.toDataValue(this.coresPerSocket, this._getType().getField("cores_per_socket")));
         structValue.setField("hot_add_enabled", BindingsUtil.toDataValue(this.hotAddEnabled, this._getType().getField("hot_add_enabled")));
         structValue.setField("hot_remove_enabled", BindingsUtil.toDataValue(this.hotRemoveEnabled, this._getType().getField("hot_remove_enabled")));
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
         return CpuDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CpuTypes.Info _newInstance(StructValue structValue) {
         return new CpuTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CpuDefinitions.info.getName());
      }

      public static final class Builder {
         private long count;
         private long coresPerSocket;
         private boolean hotAddEnabled;
         private boolean hotRemoveEnabled;

         public Builder(long count, long coresPerSocket, boolean hotAddEnabled, boolean hotRemoveEnabled) {
            this.count = count;
            this.coresPerSocket = coresPerSocket;
            this.hotAddEnabled = hotAddEnabled;
            this.hotRemoveEnabled = hotRemoveEnabled;
         }

         public CpuTypes.Info build() {
            CpuTypes.Info result = new CpuTypes.Info();
            result.setCount(this.count);
            result.setCoresPerSocket(this.coresPerSocket);
            result.setHotAddEnabled(this.hotAddEnabled);
            result.setHotRemoveEnabled(this.hotRemoveEnabled);
            return result;
         }
      }
   }
}
