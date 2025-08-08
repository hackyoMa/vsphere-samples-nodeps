package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationSpec",
   propOrder = {"options", "identity", "globalIPSettings", "nicSettingMap", "encryptionKey"}
)
public class CustomizationSpec extends DynamicData {
   protected CustomizationOptions options;
   @XmlElement(
      required = true
   )
   protected CustomizationIdentitySettings identity;
   @XmlElement(
      required = true
   )
   protected CustomizationGlobalIPSettings globalIPSettings;
   protected List<CustomizationAdapterMapping> nicSettingMap;
   @XmlElement(
      type = Byte.class
   )
   protected List<Byte> encryptionKey;

   public CustomizationOptions getOptions() {
      return this.options;
   }

   public void setOptions(CustomizationOptions var1) {
      this.options = var1;
   }

   public CustomizationIdentitySettings getIdentity() {
      return this.identity;
   }

   public void setIdentity(CustomizationIdentitySettings var1) {
      this.identity = var1;
   }

   public CustomizationGlobalIPSettings getGlobalIPSettings() {
      return this.globalIPSettings;
   }

   public void setGlobalIPSettings(CustomizationGlobalIPSettings var1) {
      this.globalIPSettings = var1;
   }

   public List<CustomizationAdapterMapping> getNicSettingMap() {
      if (this.nicSettingMap == null) {
         this.nicSettingMap = new ArrayList();
      }

      return this.nicSettingMap;
   }

   public List<Byte> getEncryptionKey() {
      if (this.encryptionKey == null) {
         this.encryptionKey = new ArrayList();
      }

      return this.encryptionKey;
   }
}
