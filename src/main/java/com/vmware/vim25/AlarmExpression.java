package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmExpression"
)
@XmlSeeAlso({OrAlarmExpression.class, AndAlarmExpression.class, EventAlarmExpression.class, MetricAlarmExpression.class, StateAlarmExpression.class})
public class AlarmExpression extends DynamicData {
}
