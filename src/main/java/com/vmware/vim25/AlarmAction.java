package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmAction"
)
@XmlSeeAlso({GroupAlarmAction.class, AlarmTriggeringAction.class})
public class AlarmAction extends DynamicData {
}
