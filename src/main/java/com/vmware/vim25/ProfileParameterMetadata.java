package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileParameterMetadata",
   propOrder = {"id", "type", "optional", "defaultValue", "hidden", "securitySensitive", "readOnly", "parameterRelations"}
)
public class ProfileParameterMetadata extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ExtendedElementDescription id;
   @XmlElement(
      required = true
   )
   protected String type;
   protected boolean optional;
   protected Object defaultValue;
   protected Boolean hidden;
   protected Boolean securitySensitive;
   protected Boolean readOnly;
   protected List<ProfileParameterMetadataParameterRelationMetadata> parameterRelations;

   public ExtendedElementDescription getId() {
      return this.id;
   }

   public void setId(ExtendedElementDescription var1) {
      this.id = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public boolean isOptional() {
      return this.optional;
   }

   public void setOptional(boolean var1) {
      this.optional = var1;
   }

   public Object getDefaultValue() {
      return this.defaultValue;
   }

   public void setDefaultValue(Object var1) {
      this.defaultValue = var1;
   }

   public Boolean isHidden() {
      return this.hidden;
   }

   public void setHidden(Boolean var1) {
      this.hidden = var1;
   }

   public Boolean isSecuritySensitive() {
      return this.securitySensitive;
   }

   public void setSecuritySensitive(Boolean var1) {
      this.securitySensitive = var1;
   }

   public Boolean isReadOnly() {
      return this.readOnly;
   }

   public void setReadOnly(Boolean var1) {
      this.readOnly = var1;
   }

   public List<ProfileParameterMetadataParameterRelationMetadata> getParameterRelations() {
      if (this.parameterRelations == null) {
         this.parameterRelations = new ArrayList();
      }

      return this.parameterRelations;
   }
}
