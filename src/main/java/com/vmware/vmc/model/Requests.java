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

public final class Requests implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long total;
   private Long queries;
   protected final StructValue __dynamicStructureFields;

   public Requests() {
      this(createEmptyStructValue());
   }

   protected Requests(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getTotal() {
      return this.total;
   }

   public void setTotal(Long total) {
      this.total = total;
   }

   public Long getQueries() {
      return this.queries;
   }

   public void setQueries(Long queries) {
      this.queries = queries;
   }

   public StructType _getType() {
      return StructDefinitions.requests;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("total", BindingsUtil.toDataValue(this.total, this._getType().getField("total")));
      structValue.setField("queries", BindingsUtil.toDataValue(this.queries, this._getType().getField("queries")));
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
      return StructDefinitions.requests;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Requests _newInstance(StructValue structValue) {
      return new Requests(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.requests.getName());
   }

   public static final class Builder {
      private Long total;
      private Long queries;

      public Requests.Builder setTotal(Long total) {
         this.total = total;
         return this;
      }

      public Requests.Builder setQueries(Long queries) {
         this.queries = queries;
         return this;
      }

      public Requests build() {
         Requests result = new Requests();
         result.setTotal(this.total);
         result.setQueries(this.queries);
         return result;
      }
   }
}
