package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileMetadata",
   propOrder = {"key", "profileTypeName", "description", "sortSpec", "profileCategory", "profileComponent", "operationMessages"}
)
public class ProfileMetadata extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   protected String profileTypeName;
   protected ExtendedDescription description;
   protected List<ProfileMetadataProfileSortSpec> sortSpec;
   protected String profileCategory;
   protected String profileComponent;
   protected List<ProfileMetadataProfileOperationMessage> operationMessages;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getProfileTypeName() {
      return this.profileTypeName;
   }

   public void setProfileTypeName(String var1) {
      this.profileTypeName = var1;
   }

   public ExtendedDescription getDescription() {
      return this.description;
   }

   public void setDescription(ExtendedDescription var1) {
      this.description = var1;
   }

   public List<ProfileMetadataProfileSortSpec> getSortSpec() {
      if (this.sortSpec == null) {
         this.sortSpec = new ArrayList();
      }

      return this.sortSpec;
   }

   public String getProfileCategory() {
      return this.profileCategory;
   }

   public void setProfileCategory(String var1) {
      this.profileCategory = var1;
   }

   public String getProfileComponent() {
      return this.profileComponent;
   }

   public void setProfileComponent(String var1) {
      this.profileComponent = var1;
   }

   public List<ProfileMetadataProfileOperationMessage> getOperationMessages() {
      if (this.operationMessages == null) {
         this.operationMessages = new ArrayList();
      }

      return this.operationMessages;
   }
}
