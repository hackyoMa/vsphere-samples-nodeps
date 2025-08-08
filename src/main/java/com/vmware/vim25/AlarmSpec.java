package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmSpec",
   propOrder = {"name", "systemName", "description", "enabled", "expression", "action", "actionFrequency", "setting"}
)
@XmlSeeAlso({AlarmInfo.class})
public class AlarmSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   protected String systemName;
   @XmlElement(
      required = true
   )
   protected String description;
   protected boolean enabled;
   @XmlElement(
      required = true
   )
   protected AlarmExpression expression;
   protected AlarmAction action;
   protected Integer actionFrequency;
   protected AlarmSetting setting;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getSystemName() {
      return this.systemName;
   }

   public void setSystemName(String var1) {
      this.systemName = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public AlarmExpression getExpression() {
      return this.expression;
   }

   public void setExpression(AlarmExpression var1) {
      this.expression = var1;
   }

   public AlarmAction getAction() {
      return this.action;
   }

   public void setAction(AlarmAction var1) {
      this.action = var1;
   }

   public Integer getActionFrequency() {
      return this.actionFrequency;
   }

   public void setActionFrequency(Integer var1) {
      this.actionFrequency = var1;
   }

   public AlarmSetting getSetting() {
      return this.setting;
   }

   public void setSetting(AlarmSetting var1) {
      this.setting = var1;
   }
}
