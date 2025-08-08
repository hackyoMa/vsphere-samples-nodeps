package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineInstantCloneSpec",
   propOrder = {"name", "location", "config", "biosUuid"}
)
public class VirtualMachineInstantCloneSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected VirtualMachineRelocateSpec location;
   protected List<OptionValue> config;
   protected String biosUuid;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public VirtualMachineRelocateSpec getLocation() {
      return this.location;
   }

   public void setLocation(VirtualMachineRelocateSpec var1) {
      this.location = var1;
   }

   public List<OptionValue> getConfig() {
      if (this.config == null) {
         this.config = new ArrayList();
      }

      return this.config;
   }

   public String getBiosUuid() {
      return this.biosUuid;
   }

   public void setBiosUuid(String var1) {
      this.biosUuid = var1;
   }
}
