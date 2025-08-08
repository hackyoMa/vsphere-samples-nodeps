package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualAppImportSpec",
   propOrder = {"name", "vAppConfigSpec", "resourcePoolSpec", "child"}
)
public class VirtualAppImportSpec extends ImportSpec {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected VAppConfigSpec vAppConfigSpec;
   @XmlElement(
      required = true
   )
   protected ResourceConfigSpec resourcePoolSpec;
   protected List<ImportSpec> child;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public VAppConfigSpec getVAppConfigSpec() {
      return this.vAppConfigSpec;
   }

   public void setVAppConfigSpec(VAppConfigSpec var1) {
      this.vAppConfigSpec = var1;
   }

   public ResourceConfigSpec getResourcePoolSpec() {
      return this.resourcePoolSpec;
   }

   public void setResourcePoolSpec(ResourceConfigSpec var1) {
      this.resourcePoolSpec = var1;
   }

   public List<ImportSpec> getChild() {
      if (this.child == null) {
         this.child = new ArrayList();
      }

      return this.child;
   }
}
