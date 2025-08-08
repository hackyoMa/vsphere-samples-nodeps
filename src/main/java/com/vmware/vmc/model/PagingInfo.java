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

public final class PagingInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Boolean sortOrderAscending;
   private Long totalCount;
   private Long startIndex;
   private String sortBy;
   private Long pageSize;
   protected final StructValue __dynamicStructureFields;

   public PagingInfo() {
      this(createEmptyStructValue());
   }

   protected PagingInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Boolean getSortOrderAscending() {
      return this.sortOrderAscending;
   }

   public void setSortOrderAscending(Boolean sortOrderAscending) {
      this.sortOrderAscending = sortOrderAscending;
   }

   public Long getTotalCount() {
      return this.totalCount;
   }

   public void setTotalCount(Long totalCount) {
      this.totalCount = totalCount;
   }

   public Long getStartIndex() {
      return this.startIndex;
   }

   public void setStartIndex(Long startIndex) {
      this.startIndex = startIndex;
   }

   public String getSortBy() {
      return this.sortBy;
   }

   public void setSortBy(String sortBy) {
      this.sortBy = sortBy;
   }

   public Long getPageSize() {
      return this.pageSize;
   }

   public void setPageSize(Long pageSize) {
      this.pageSize = pageSize;
   }

   public StructType _getType() {
      return StructDefinitions.pagingInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("sortOrderAscending", BindingsUtil.toDataValue(this.sortOrderAscending, this._getType().getField("sortOrderAscending")));
      structValue.setField("totalCount", BindingsUtil.toDataValue(this.totalCount, this._getType().getField("totalCount")));
      structValue.setField("startIndex", BindingsUtil.toDataValue(this.startIndex, this._getType().getField("startIndex")));
      structValue.setField("sortBy", BindingsUtil.toDataValue(this.sortBy, this._getType().getField("sortBy")));
      structValue.setField("pageSize", BindingsUtil.toDataValue(this.pageSize, this._getType().getField("pageSize")));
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
      return StructDefinitions.pagingInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static PagingInfo _newInstance(StructValue structValue) {
      return new PagingInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.pagingInfo.getName());
   }

   public static final class Builder {
      private Boolean sortOrderAscending;
      private Long totalCount;
      private Long startIndex;
      private String sortBy;
      private Long pageSize;

      public PagingInfo.Builder setSortOrderAscending(Boolean sortOrderAscending) {
         this.sortOrderAscending = sortOrderAscending;
         return this;
      }

      public PagingInfo.Builder setTotalCount(Long totalCount) {
         this.totalCount = totalCount;
         return this;
      }

      public PagingInfo.Builder setStartIndex(Long startIndex) {
         this.startIndex = startIndex;
         return this;
      }

      public PagingInfo.Builder setSortBy(String sortBy) {
         this.sortBy = sortBy;
         return this;
      }

      public PagingInfo.Builder setPageSize(Long pageSize) {
         this.pageSize = pageSize;
         return this;
      }

      public PagingInfo build() {
         PagingInfo result = new PagingInfo();
         result.setSortOrderAscending(this.sortOrderAscending);
         result.setTotalCount(this.totalCount);
         result.setStartIndex(this.startIndex);
         result.setSortBy(this.sortBy);
         result.setPageSize(this.pageSize);
         return result;
      }
   }
}
