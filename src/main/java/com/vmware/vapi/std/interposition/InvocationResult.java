package com.vmware.vapi.std.interposition;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class InvocationResult implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private InvocationResult.ResultType resultType;
   private DataValue output;
   private Structure error;
   protected final StructValue __dynamicStructureFields;

   public InvocationResult(InvocationResult.ResultType resultType, DataValue output, Structure error) {
      this(createEmptyStructValue(), resultType, output, error);
   }

   public InvocationResult() {
      this(createEmptyStructValue());
   }

   protected InvocationResult(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   protected InvocationResult(StructValue __dynamicStructureFields, InvocationResult.ResultType resultType, DataValue output, Structure error) {
      this(__dynamicStructureFields);
      this.resultType = resultType;
      this.output = output;
      this.error = error;
   }

   public InvocationResult.ResultType getResultType() {
      return this.resultType;
   }

   public void setResultType(InvocationResult.ResultType resultType) {
      this.resultType = resultType;
   }

   public DataValue getOutput() {
      return this.output;
   }

   public void setOutput(DataValue output) {
      this.output = output;
   }

   public Structure getError() {
      return this.error;
   }

   public void setError(Structure error) {
      this.error = error;
   }

   public StructType _getType() {
      return StructDefinitions.invocationResult;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("result_type", BindingsUtil.toDataValue(this.resultType, this._getType().getField("result_type")));
      structValue.setField("output", BindingsUtil.toDataValue(this.output, this._getType().getField("output")));
      structValue.setField("error", BindingsUtil.toDataValue(this.error, this._getType().getField("error")));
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
      return StructDefinitions.invocationResult;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static InvocationResult _newInstance(StructValue structValue) {
      return new InvocationResult(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.invocationResult.getName());
   }

   public static final class Builder {
      private InvocationResult.ResultType resultType;
      private DataValue output;
      private Structure error;

      public Builder(InvocationResult.ResultType resultType) {
         this.resultType = resultType;
      }

      public InvocationResult.Builder setOutput(DataValue output) {
         this.output = output;
         return this;
      }

      public InvocationResult.Builder setError(Structure error) {
         this.error = error;
         return this;
      }

      public InvocationResult build() {
         InvocationResult result = new InvocationResult();
         result.setResultType(this.resultType);
         result.setOutput(this.output);
         result.setError(this.error);
         return result;
      }
   }

   public static final class ResultType extends ApiEnumeration<InvocationResult.ResultType> {
      public static final InvocationResult.ResultType NORMAL_RESULT = new InvocationResult.ResultType("NORMAL_RESULT");
      public static final InvocationResult.ResultType ERROR_RESULT = new InvocationResult.ResultType("ERROR_RESULT");
      private static final long serialVersionUID = 1L;
      private static final InvocationResult.ResultType[] $VALUES;
      private static final Map<String, InvocationResult.ResultType> $NAME_TO_VALUE_MAP;

      private ResultType() {
         super(InvocationResult.ResultType.Values._UNKNOWN.name());
      }

      private ResultType(String name) {
         super(name);
      }

      public static InvocationResult.ResultType[] values() {
         return (InvocationResult.ResultType[])$VALUES.clone();
      }

      public static InvocationResult.ResultType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            InvocationResult.ResultType predefined = (InvocationResult.ResultType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new InvocationResult.ResultType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == InvocationResult.ResultType.Values._UNKNOWN;
      }

      public InvocationResult.ResultType.Values getEnumValue() {
         try {
            return InvocationResult.ResultType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return InvocationResult.ResultType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new InvocationResult.ResultType[]{NORMAL_RESULT, ERROR_RESULT};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         NORMAL_RESULT,
         ERROR_RESULT,
         _UNKNOWN;
      }
   }
}
