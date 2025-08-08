package com.vmware.vapi.metadata;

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

public final class SourceInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private SourceType type;
   private String fileName;
   private String remoteAddr;
   private String msgProtocol;
   protected final StructValue __dynamicStructureFields;

   public SourceInfo() {
      this(createEmptyStructValue());
   }

   protected SourceInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public SourceType getType() {
      return this.type;
   }

   public void setType(SourceType type) {
      this.type = type;
   }

   public String getFileName() {
      return this.fileName;
   }

   public void setFileName(String fileName) {
      this.fileName = fileName;
   }

   public String getRemoteAddr() {
      return this.remoteAddr;
   }

   public void setRemoteAddr(String remoteAddr) {
      this.remoteAddr = remoteAddr;
   }

   public String getMsgProtocol() {
      return this.msgProtocol;
   }

   public void setMsgProtocol(String msgProtocol) {
      this.msgProtocol = msgProtocol;
   }

   public StructType _getType() {
      return StructDefinitions.sourceInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("file_name", BindingsUtil.toDataValue(this.fileName, this._getType().getField("file_name")));
      structValue.setField("remote_addr", BindingsUtil.toDataValue(this.remoteAddr, this._getType().getField("remote_addr")));
      structValue.setField("msg_protocol", BindingsUtil.toDataValue(this.msgProtocol, this._getType().getField("msg_protocol")));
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
      return StructDefinitions.sourceInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SourceInfo _newInstance(StructValue structValue) {
      return new SourceInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sourceInfo.getName());
   }

   public static final class Builder {
      private SourceType type;
      private String fileName;
      private String remoteAddr;
      private String msgProtocol;

      public Builder(SourceType type) {
         this.type = type;
      }

      public SourceInfo.Builder setFileName(String fileName) {
         this.fileName = fileName;
         return this;
      }

      public SourceInfo.Builder setRemoteAddr(String remoteAddr) {
         this.remoteAddr = remoteAddr;
         return this;
      }

      public SourceInfo.Builder setMsgProtocol(String msgProtocol) {
         this.msgProtocol = msgProtocol;
         return this;
      }

      public SourceInfo build() {
         SourceInfo result = new SourceInfo();
         result.setType(this.type);
         result.setFileName(this.fileName);
         result.setRemoteAddr(this.remoteAddr);
         result.setMsgProtocol(this.msgProtocol);
         return result;
      }
   }
}
