package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.net.URI;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class LocationSpec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private URI location;
   private String locationUser;
   private char[] locationPassword;
   protected final StructValue __dynamicStructureFields;

   public LocationSpec() {
      this(createEmptyStructValue());
   }

   protected LocationSpec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public URI getLocation() {
      return this.location;
   }

   public void setLocation(URI location) {
      this.location = location;
   }

   public String getLocationUser() {
      return this.locationUser;
   }

   public void setLocationUser(String locationUser) {
      this.locationUser = locationUser;
   }

   public char[] getLocationPassword() {
      return this.locationPassword;
   }

   public void setLocationPassword(char[] locationPassword) {
      this.locationPassword = locationPassword;
   }

   public StructType _getType() {
      return StructDefinitions.locationSpec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("location", BindingsUtil.toDataValue(this.location, this._getType().getField("location")));
      structValue.setField("location_user", BindingsUtil.toDataValue(this.locationUser, this._getType().getField("location_user")));
      structValue.setField("location_password", BindingsUtil.toDataValue(this.locationPassword, this._getType().getField("location_password")));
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
      return StructDefinitions.locationSpec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static LocationSpec _newInstance(StructValue structValue) {
      return new LocationSpec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.locationSpec.getName());
   }

   public static final class Builder {
      private URI location;
      private String locationUser;
      private char[] locationPassword;

      public Builder(URI location) {
         this.location = location;
      }

      public LocationSpec.Builder setLocationUser(String locationUser) {
         this.locationUser = locationUser;
         return this;
      }

      public LocationSpec.Builder setLocationPassword(char[] locationPassword) {
         this.locationPassword = locationPassword;
         return this;
      }

      public LocationSpec build() {
         LocationSpec result = new LocationSpec();
         result.setLocation(this.location);
         result.setLocationUser(this.locationUser);
         result.setLocationPassword(this.locationPassword);
         return result;
      }
   }
}
