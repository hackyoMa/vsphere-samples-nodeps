package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IscsiMigrationDependency",
   propOrder = {"migrationAllowed", "disallowReason", "dependency"}
)
public class IscsiMigrationDependency extends DynamicData {
   protected boolean migrationAllowed;
   protected IscsiStatus disallowReason;
   protected List<IscsiDependencyEntity> dependency;

   public boolean isMigrationAllowed() {
      return this.migrationAllowed;
   }

   public void setMigrationAllowed(boolean var1) {
      this.migrationAllowed = var1;
   }

   public IscsiStatus getDisallowReason() {
      return this.disallowReason;
   }

   public void setDisallowReason(IscsiStatus var1) {
      this.disallowReason = var1;
   }

   public List<IscsiDependencyEntity> getDependency() {
      if (this.dependency == null) {
         this.dependency = new ArrayList();
      }

      return this.dependency;
   }
}
