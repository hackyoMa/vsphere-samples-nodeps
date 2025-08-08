package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterConfigSpec",
   propOrder = {"dasConfig", "dasVmConfigSpec", "drsConfig", "drsVmConfigSpec", "rulesSpec"}
)
public class ClusterConfigSpec extends DynamicData {
   protected ClusterDasConfigInfo dasConfig;
   protected List<ClusterDasVmConfigSpec> dasVmConfigSpec;
   protected ClusterDrsConfigInfo drsConfig;
   protected List<ClusterDrsVmConfigSpec> drsVmConfigSpec;
   protected List<ClusterRuleSpec> rulesSpec;

   public ClusterDasConfigInfo getDasConfig() {
      return this.dasConfig;
   }

   public void setDasConfig(ClusterDasConfigInfo var1) {
      this.dasConfig = var1;
   }

   public List<ClusterDasVmConfigSpec> getDasVmConfigSpec() {
      if (this.dasVmConfigSpec == null) {
         this.dasVmConfigSpec = new ArrayList();
      }

      return this.dasVmConfigSpec;
   }

   public ClusterDrsConfigInfo getDrsConfig() {
      return this.drsConfig;
   }

   public void setDrsConfig(ClusterDrsConfigInfo var1) {
      this.drsConfig = var1;
   }

   public List<ClusterDrsVmConfigSpec> getDrsVmConfigSpec() {
      if (this.drsVmConfigSpec == null) {
         this.drsVmConfigSpec = new ArrayList();
      }

      return this.drsVmConfigSpec;
   }

   public List<ClusterRuleSpec> getRulesSpec() {
      if (this.rulesSpec == null) {
         this.rulesSpec = new ArrayList();
      }

      return this.rulesSpec;
   }
}
