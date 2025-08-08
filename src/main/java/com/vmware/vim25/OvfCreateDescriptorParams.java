package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfCreateDescriptorParams",
   propOrder = {"ovfFiles", "name", "description", "includeImageFiles", "exportOption", "snapshot"}
)
public class OvfCreateDescriptorParams extends DynamicData {
   protected List<OvfFile> ovfFiles;
   protected String name;
   protected String description;
   protected Boolean includeImageFiles;
   protected List<String> exportOption;
   protected ManagedObjectReference snapshot;

   public List<OvfFile> getOvfFiles() {
      if (this.ovfFiles == null) {
         this.ovfFiles = new ArrayList();
      }

      return this.ovfFiles;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public Boolean isIncludeImageFiles() {
      return this.includeImageFiles;
   }

   public void setIncludeImageFiles(Boolean var1) {
      this.includeImageFiles = var1;
   }

   public List<String> getExportOption() {
      if (this.exportOption == null) {
         this.exportOption = new ArrayList();
      }

      return this.exportOption;
   }

   public ManagedObjectReference getSnapshot() {
      return this.snapshot;
   }

   public void setSnapshot(ManagedObjectReference var1) {
      this.snapshot = var1;
   }
}
