package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterAction",
   propOrder = {"type", "target"}
)
@XmlSeeAlso({PlacementAction.class, StoragePlacementAction.class, StorageMigrationAction.class, ClusterHostInfraUpdateHaModeAction.class, HbrDiskMigrationAction.class, ClusterInitialPlacementAction.class, ClusterMigrationAction.class, ClusterHostPowerAction.class})
public class ClusterAction extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String type;
   protected ManagedObjectReference target;

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public ManagedObjectReference getTarget() {
      return this.target;
   }

   public void setTarget(ManagedObjectReference var1) {
      this.target = var1;
   }
}
