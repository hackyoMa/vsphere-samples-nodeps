package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LicenseAssignmentManagerLicenseAssignment",
   propOrder = {"entityId", "scope", "entityDisplayName", "assignedLicense", "properties"}
)
public class LicenseAssignmentManagerLicenseAssignment extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String entityId;
   protected String scope;
   protected String entityDisplayName;
   @XmlElement(
      required = true
   )
   protected LicenseManagerLicenseInfo assignedLicense;
   protected List<KeyAnyValue> properties;

   public String getEntityId() {
      return this.entityId;
   }

   public void setEntityId(String var1) {
      this.entityId = var1;
   }

   public String getScope() {
      return this.scope;
   }

   public void setScope(String var1) {
      this.scope = var1;
   }

   public String getEntityDisplayName() {
      return this.entityDisplayName;
   }

   public void setEntityDisplayName(String var1) {
      this.entityDisplayName = var1;
   }

   public LicenseManagerLicenseInfo getAssignedLicense() {
      return this.assignedLicense;
   }

   public void setAssignedLicense(LicenseManagerLicenseInfo var1) {
      this.assignedLicense = var1;
   }

   public List<KeyAnyValue> getProperties() {
      if (this.properties == null) {
         this.properties = new ArrayList();
      }

      return this.properties;
   }
}
