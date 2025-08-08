package com.vmware.appliance;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface MonitoringTypes {
   public static final class MonitoredItem implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String id;
      private String name;
      private String units;
      private String category;
      private String instance;
      private String description;
      protected final StructValue __dynamicStructureFields;

      public MonitoredItem() {
         this(createEmptyStructValue());
      }

      protected MonitoredItem(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getId() {
         return this.id;
      }

      public void setId(String id) {
         this.id = id;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getUnits() {
         return this.units;
      }

      public void setUnits(String units) {
         this.units = units;
      }

      public String getCategory() {
         return this.category;
      }

      public void setCategory(String category) {
         this.category = category;
      }

      public String getInstance() {
         return this.instance;
      }

      public void setInstance(String instance) {
         this.instance = instance;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public StructType _getType() {
         return MonitoringDefinitions.monitoredItem;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("units", BindingsUtil.toDataValue(this.units, this._getType().getField("units")));
         structValue.setField("category", BindingsUtil.toDataValue(this.category, this._getType().getField("category")));
         structValue.setField("instance", BindingsUtil.toDataValue(this.instance, this._getType().getField("instance")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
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
         return MonitoringDefinitions.monitoredItem;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static MonitoringTypes.MonitoredItem _newInstance(StructValue structValue) {
         return new MonitoringTypes.MonitoredItem(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(MonitoringDefinitions.monitoredItem.getName());
      }

      public static final class Builder {
         private String id;
         private String name;
         private String units;
         private String category;
         private String instance;
         private String description;

         public Builder(String id, String name, String units, String category, String instance, String description) {
            this.id = id;
            this.name = name;
            this.units = units;
            this.category = category;
            this.instance = instance;
            this.description = description;
         }

         public MonitoringTypes.MonitoredItem build() {
            MonitoringTypes.MonitoredItem result = new MonitoringTypes.MonitoredItem();
            result.setId(this.id);
            result.setName(this.name);
            result.setUnits(this.units);
            result.setCategory(this.category);
            result.setInstance(this.instance);
            result.setDescription(this.description);
            return result;
         }
      }
   }

   public static final class MonitoredItemDataRequest implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private List<String> names;
      private MonitoringTypes.IntervalType interval;
      private MonitoringTypes.FunctionType function;
      private Calendar startTime;
      private Calendar endTime;
      protected final StructValue __dynamicStructureFields;

      public MonitoredItemDataRequest() {
         this(createEmptyStructValue());
      }

      protected MonitoredItemDataRequest(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public List<String> getNames() {
         return this.names;
      }

      public void setNames(List<String> names) {
         this.names = names;
      }

      public MonitoringTypes.IntervalType getInterval() {
         return this.interval;
      }

      public void setInterval(MonitoringTypes.IntervalType interval) {
         this.interval = interval;
      }

      public MonitoringTypes.FunctionType getFunction() {
         return this.function;
      }

      public void setFunction(MonitoringTypes.FunctionType function) {
         this.function = function;
      }

      public Calendar getStartTime() {
         return this.startTime;
      }

      public void setStartTime(Calendar startTime) {
         this.startTime = startTime;
      }

      public Calendar getEndTime() {
         return this.endTime;
      }

      public void setEndTime(Calendar endTime) {
         this.endTime = endTime;
      }

      public StructType _getType() {
         return MonitoringDefinitions.monitoredItemDataRequest;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("names", BindingsUtil.toDataValue(this.names, this._getType().getField("names")));
         structValue.setField("interval", BindingsUtil.toDataValue(this.interval, this._getType().getField("interval")));
         structValue.setField("function", BindingsUtil.toDataValue(this.function, this._getType().getField("function")));
         structValue.setField("start_time", BindingsUtil.toDataValue(this.startTime, this._getType().getField("start_time")));
         structValue.setField("end_time", BindingsUtil.toDataValue(this.endTime, this._getType().getField("end_time")));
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
         return MonitoringDefinitions.monitoredItemDataRequest;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static MonitoringTypes.MonitoredItemDataRequest _newInstance(StructValue structValue) {
         return new MonitoringTypes.MonitoredItemDataRequest(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(MonitoringDefinitions.monitoredItemDataRequest.getName());
      }

      public static final class Builder {
         private List<String> names;
         private MonitoringTypes.IntervalType interval;
         private MonitoringTypes.FunctionType function;
         private Calendar startTime;
         private Calendar endTime;

         public Builder(List<String> names, MonitoringTypes.IntervalType interval, MonitoringTypes.FunctionType function, Calendar startTime, Calendar endTime) {
            this.names = names;
            this.interval = interval;
            this.function = function;
            this.startTime = startTime;
            this.endTime = endTime;
         }

         public MonitoringTypes.MonitoredItemDataRequest build() {
            MonitoringTypes.MonitoredItemDataRequest result = new MonitoringTypes.MonitoredItemDataRequest();
            result.setNames(this.names);
            result.setInterval(this.interval);
            result.setFunction(this.function);
            result.setStartTime(this.startTime);
            result.setEndTime(this.endTime);
            return result;
         }
      }
   }

   public static final class MonitoredItemData implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private MonitoringTypes.IntervalType interval;
      private MonitoringTypes.FunctionType function;
      private Calendar startTime;
      private Calendar endTime;
      private List<String> data;
      protected final StructValue __dynamicStructureFields;

      public MonitoredItemData() {
         this(createEmptyStructValue());
      }

      protected MonitoredItemData(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public MonitoringTypes.IntervalType getInterval() {
         return this.interval;
      }

      public void setInterval(MonitoringTypes.IntervalType interval) {
         this.interval = interval;
      }

      public MonitoringTypes.FunctionType getFunction() {
         return this.function;
      }

      public void setFunction(MonitoringTypes.FunctionType function) {
         this.function = function;
      }

      public Calendar getStartTime() {
         return this.startTime;
      }

      public void setStartTime(Calendar startTime) {
         this.startTime = startTime;
      }

      public Calendar getEndTime() {
         return this.endTime;
      }

      public void setEndTime(Calendar endTime) {
         this.endTime = endTime;
      }

      public List<String> getData() {
         return this.data;
      }

      public void setData(List<String> data) {
         this.data = data;
      }

      public StructType _getType() {
         return MonitoringDefinitions.monitoredItemData;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("interval", BindingsUtil.toDataValue(this.interval, this._getType().getField("interval")));
         structValue.setField("function", BindingsUtil.toDataValue(this.function, this._getType().getField("function")));
         structValue.setField("start_time", BindingsUtil.toDataValue(this.startTime, this._getType().getField("start_time")));
         structValue.setField("end_time", BindingsUtil.toDataValue(this.endTime, this._getType().getField("end_time")));
         structValue.setField("data", BindingsUtil.toDataValue(this.data, this._getType().getField("data")));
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
         return MonitoringDefinitions.monitoredItemData;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static MonitoringTypes.MonitoredItemData _newInstance(StructValue structValue) {
         return new MonitoringTypes.MonitoredItemData(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(MonitoringDefinitions.monitoredItemData.getName());
      }

      public static final class Builder {
         private String name;
         private MonitoringTypes.IntervalType interval;
         private MonitoringTypes.FunctionType function;
         private Calendar startTime;
         private Calendar endTime;
         private List<String> data;

         public Builder(String name, MonitoringTypes.IntervalType interval, MonitoringTypes.FunctionType function, Calendar startTime, Calendar endTime, List<String> data) {
            this.name = name;
            this.interval = interval;
            this.function = function;
            this.startTime = startTime;
            this.endTime = endTime;
            this.data = data;
         }

         public MonitoringTypes.MonitoredItemData build() {
            MonitoringTypes.MonitoredItemData result = new MonitoringTypes.MonitoredItemData();
            result.setName(this.name);
            result.setInterval(this.interval);
            result.setFunction(this.function);
            result.setStartTime(this.startTime);
            result.setEndTime(this.endTime);
            result.setData(this.data);
            return result;
         }
      }
   }

   public static final class IntervalType extends ApiEnumeration<MonitoringTypes.IntervalType> {
      public static final MonitoringTypes.IntervalType MINUTES30 = new MonitoringTypes.IntervalType("MINUTES30");
      public static final MonitoringTypes.IntervalType HOURS2 = new MonitoringTypes.IntervalType("HOURS2");
      public static final MonitoringTypes.IntervalType MINUTES5 = new MonitoringTypes.IntervalType("MINUTES5");
      public static final MonitoringTypes.IntervalType DAY1 = new MonitoringTypes.IntervalType("DAY1");
      public static final MonitoringTypes.IntervalType HOURS6 = new MonitoringTypes.IntervalType("HOURS6");
      private static final long serialVersionUID = 1L;
      private static final MonitoringTypes.IntervalType[] $VALUES;
      private static final Map<String, MonitoringTypes.IntervalType> $NAME_TO_VALUE_MAP;

      private IntervalType() {
         super(MonitoringTypes.IntervalType.Values._UNKNOWN.name());
      }

      private IntervalType(String name) {
         super(name);
      }

      public static MonitoringTypes.IntervalType[] values() {
         return (MonitoringTypes.IntervalType[])$VALUES.clone();
      }

      public static MonitoringTypes.IntervalType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            MonitoringTypes.IntervalType predefined = (MonitoringTypes.IntervalType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new MonitoringTypes.IntervalType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == MonitoringTypes.IntervalType.Values._UNKNOWN;
      }

      public MonitoringTypes.IntervalType.Values getEnumValue() {
         try {
            return MonitoringTypes.IntervalType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return MonitoringTypes.IntervalType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new MonitoringTypes.IntervalType[]{MINUTES30, HOURS2, MINUTES5, DAY1, HOURS6};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         MINUTES30,
         HOURS2,
         MINUTES5,
         DAY1,
         HOURS6,
         _UNKNOWN;
      }
   }

   public static final class FunctionType extends ApiEnumeration<MonitoringTypes.FunctionType> {
      public static final MonitoringTypes.FunctionType COUNT = new MonitoringTypes.FunctionType("COUNT");
      public static final MonitoringTypes.FunctionType MAX = new MonitoringTypes.FunctionType("MAX");
      public static final MonitoringTypes.FunctionType AVG = new MonitoringTypes.FunctionType("AVG");
      public static final MonitoringTypes.FunctionType MIN = new MonitoringTypes.FunctionType("MIN");
      private static final long serialVersionUID = 1L;
      private static final MonitoringTypes.FunctionType[] $VALUES;
      private static final Map<String, MonitoringTypes.FunctionType> $NAME_TO_VALUE_MAP;

      private FunctionType() {
         super(MonitoringTypes.FunctionType.Values._UNKNOWN.name());
      }

      private FunctionType(String name) {
         super(name);
      }

      public static MonitoringTypes.FunctionType[] values() {
         return (MonitoringTypes.FunctionType[])$VALUES.clone();
      }

      public static MonitoringTypes.FunctionType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            MonitoringTypes.FunctionType predefined = (MonitoringTypes.FunctionType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new MonitoringTypes.FunctionType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == MonitoringTypes.FunctionType.Values._UNKNOWN;
      }

      public MonitoringTypes.FunctionType.Values getEnumValue() {
         try {
            return MonitoringTypes.FunctionType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return MonitoringTypes.FunctionType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new MonitoringTypes.FunctionType[]{COUNT, MAX, AVG, MIN};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         COUNT,
         MAX,
         AVG,
         MIN,
         _UNKNOWN;
      }
   }
}
