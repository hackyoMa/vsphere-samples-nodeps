package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileProfileStructure",
   propOrder = {"profileTypeName", "child"}
)
public class ProfileProfileStructure extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String profileTypeName;
   protected List<ProfileProfileStructureProperty> child;

   public String getProfileTypeName() {
      return this.profileTypeName;
   }

   public void setProfileTypeName(String var1) {
      this.profileTypeName = var1;
   }

   public List<ProfileProfileStructureProperty> getChild() {
      if (this.child == null) {
         this.child = new ArrayList();
      }

      return this.child;
   }
}
