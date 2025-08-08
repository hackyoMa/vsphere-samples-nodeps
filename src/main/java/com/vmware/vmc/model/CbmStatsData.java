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

public final class CbmStatsData implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<CbmStatistic> vnic9;
   private List<CbmStatistic> vnic8;
   private List<CbmStatistic> vnic7;
   private List<CbmStatistic> vnic6;
   private List<CbmStatistic> vnic5;
   private List<CbmStatistic> vnic4;
   private List<CbmStatistic> vnic3;
   private List<CbmStatistic> vnic2;
   private List<CbmStatistic> vnic1;
   private List<CbmStatistic> vnic0;
   protected final StructValue __dynamicStructureFields;

   public CbmStatsData() {
      this(createEmptyStructValue());
   }

   protected CbmStatsData(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<CbmStatistic> getVnic9() {
      return this.vnic9;
   }

   public void setVnic9(List<CbmStatistic> vnic9) {
      this.vnic9 = vnic9;
   }

   public List<CbmStatistic> getVnic8() {
      return this.vnic8;
   }

   public void setVnic8(List<CbmStatistic> vnic8) {
      this.vnic8 = vnic8;
   }

   public List<CbmStatistic> getVnic7() {
      return this.vnic7;
   }

   public void setVnic7(List<CbmStatistic> vnic7) {
      this.vnic7 = vnic7;
   }

   public List<CbmStatistic> getVnic6() {
      return this.vnic6;
   }

   public void setVnic6(List<CbmStatistic> vnic6) {
      this.vnic6 = vnic6;
   }

   public List<CbmStatistic> getVnic5() {
      return this.vnic5;
   }

   public void setVnic5(List<CbmStatistic> vnic5) {
      this.vnic5 = vnic5;
   }

   public List<CbmStatistic> getVnic4() {
      return this.vnic4;
   }

   public void setVnic4(List<CbmStatistic> vnic4) {
      this.vnic4 = vnic4;
   }

   public List<CbmStatistic> getVnic3() {
      return this.vnic3;
   }

   public void setVnic3(List<CbmStatistic> vnic3) {
      this.vnic3 = vnic3;
   }

   public List<CbmStatistic> getVnic2() {
      return this.vnic2;
   }

   public void setVnic2(List<CbmStatistic> vnic2) {
      this.vnic2 = vnic2;
   }

   public List<CbmStatistic> getVnic1() {
      return this.vnic1;
   }

   public void setVnic1(List<CbmStatistic> vnic1) {
      this.vnic1 = vnic1;
   }

   public List<CbmStatistic> getVnic0() {
      return this.vnic0;
   }

   public void setVnic0(List<CbmStatistic> vnic0) {
      this.vnic0 = vnic0;
   }

   public StructType _getType() {
      return StructDefinitions.cbmStatsData;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("vnic_9", BindingsUtil.toDataValue(this.vnic9, this._getType().getField("vnic_9")));
      structValue.setField("vnic_8", BindingsUtil.toDataValue(this.vnic8, this._getType().getField("vnic_8")));
      structValue.setField("vnic_7", BindingsUtil.toDataValue(this.vnic7, this._getType().getField("vnic_7")));
      structValue.setField("vnic_6", BindingsUtil.toDataValue(this.vnic6, this._getType().getField("vnic_6")));
      structValue.setField("vnic_5", BindingsUtil.toDataValue(this.vnic5, this._getType().getField("vnic_5")));
      structValue.setField("vnic_4", BindingsUtil.toDataValue(this.vnic4, this._getType().getField("vnic_4")));
      structValue.setField("vnic_3", BindingsUtil.toDataValue(this.vnic3, this._getType().getField("vnic_3")));
      structValue.setField("vnic_2", BindingsUtil.toDataValue(this.vnic2, this._getType().getField("vnic_2")));
      structValue.setField("vnic_1", BindingsUtil.toDataValue(this.vnic1, this._getType().getField("vnic_1")));
      structValue.setField("vnic_0", BindingsUtil.toDataValue(this.vnic0, this._getType().getField("vnic_0")));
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
      return StructDefinitions.cbmStatsData;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static CbmStatsData _newInstance(StructValue structValue) {
      return new CbmStatsData(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.cbmStatsData.getName());
   }

   public static final class Builder {
      private List<CbmStatistic> vnic9;
      private List<CbmStatistic> vnic8;
      private List<CbmStatistic> vnic7;
      private List<CbmStatistic> vnic6;
      private List<CbmStatistic> vnic5;
      private List<CbmStatistic> vnic4;
      private List<CbmStatistic> vnic3;
      private List<CbmStatistic> vnic2;
      private List<CbmStatistic> vnic1;
      private List<CbmStatistic> vnic0;

      public CbmStatsData.Builder setVnic9(List<CbmStatistic> vnic9) {
         this.vnic9 = vnic9;
         return this;
      }

      public CbmStatsData.Builder setVnic8(List<CbmStatistic> vnic8) {
         this.vnic8 = vnic8;
         return this;
      }

      public CbmStatsData.Builder setVnic7(List<CbmStatistic> vnic7) {
         this.vnic7 = vnic7;
         return this;
      }

      public CbmStatsData.Builder setVnic6(List<CbmStatistic> vnic6) {
         this.vnic6 = vnic6;
         return this;
      }

      public CbmStatsData.Builder setVnic5(List<CbmStatistic> vnic5) {
         this.vnic5 = vnic5;
         return this;
      }

      public CbmStatsData.Builder setVnic4(List<CbmStatistic> vnic4) {
         this.vnic4 = vnic4;
         return this;
      }

      public CbmStatsData.Builder setVnic3(List<CbmStatistic> vnic3) {
         this.vnic3 = vnic3;
         return this;
      }

      public CbmStatsData.Builder setVnic2(List<CbmStatistic> vnic2) {
         this.vnic2 = vnic2;
         return this;
      }

      public CbmStatsData.Builder setVnic1(List<CbmStatistic> vnic1) {
         this.vnic1 = vnic1;
         return this;
      }

      public CbmStatsData.Builder setVnic0(List<CbmStatistic> vnic0) {
         this.vnic0 = vnic0;
         return this;
      }

      public CbmStatsData build() {
         CbmStatsData result = new CbmStatsData();
         result.setVnic9(this.vnic9);
         result.setVnic8(this.vnic8);
         result.setVnic7(this.vnic7);
         result.setVnic6(this.vnic6);
         result.setVnic5(this.vnic5);
         result.setVnic4(this.vnic4);
         result.setVnic3(this.vnic3);
         result.setVnic2(this.vnic2);
         result.setVnic1(this.vnic1);
         result.setVnic0(this.vnic0);
         return result;
      }
   }
}
