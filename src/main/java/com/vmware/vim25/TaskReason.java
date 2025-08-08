package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "TaskReason"
)
@XmlSeeAlso({TaskReasonAlarm.class, TaskReasonSystem.class, TaskReasonSchedule.class, TaskReasonUser.class})
public class TaskReason extends DynamicData {
}
