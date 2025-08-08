package com.vmware.vmc.model;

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

public final class CbmStatistic implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long vnic;
   private Long timestamp;
   private Double out;
   private Double in;
   protected final StructValue __dynamicStructureFields;

   public CbmStatistic() {
      this(createEmptyStructValue());
   }

   protected CbmStatistic(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getVnic() {
      return this.vnic;
   }

   public void setVnic(Long vnic) {
      this.vnic = vnic;
   }

   public Long getTimestamp() {
      return this.timestamp;
   }

   public void setTimestamp(Long timestamp) {
      this.timestamp = timestamp;
   }

   public Double getOut() {
      return this.out;
   }

   public void setOut(Double out) {
      this.out = out;
   }

   public Double getIn() {
      return this.in;
   }

   public void setIn(Double in) {
      this.in = in;
   }

   public StructType _getType() {
      return StructDefinitions.cbmStatistic;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("vnic", BindingsUtil.toDataValue(this.vnic, this._getType().getField("vnic")));
      structValue.setField("timestamp", BindingsUtil.toDataValue(this.timestamp, this._getType().getField("timestamp")));
      structValue.setField("out", BindingsUtil.toDataValue(this.out, this._getType().getField("out")));
      structValue.setField("in", BindingsUtil.toDataValue(this.in, this._getType().getField("in")));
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
      return StructDefinitions.cbmStatistic;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static CbmStatistic _newInstance(StructValue structValue) {
      return new CbmStatistic(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.cbmStatistic.getName());
   }

   public static final class Builder {
      private Long vnic;
      private Long timestamp;
      private Double out;
      private Double in;

      public CbmStatistic.Builder setVnic(Long vnic) {
         this.vnic = vnic;
         return this;
      }

      public CbmStatistic.Builder setTimestamp(Long timestamp) {
         this.timestamp = timestamp;
         return this;
      }

      public CbmStatistic.Builder setOut(Double out) {
         this.out = out;
         return this;
      }

      public CbmStatistic.Builder setIn(Double in) {
         this.in = in;
         return this;
      }

      public CbmStatistic build() {
         CbmStatistic result = new CbmStatistic();
         result.setVnic(this.vnic);
         result.setTimestamp(this.timestamp);
         result.setOut(this.out);
         result.setIn(this.in);
         return result;
      }
   }
}
