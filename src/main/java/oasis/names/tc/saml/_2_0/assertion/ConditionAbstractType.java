package oasis.names.tc.saml._2_0.assertion;

import com.rsa.names._2009._12.std_ext.saml2.RenewRestrictionType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;
import oasis.names.tc.saml._2_0.conditions.delegation.DelegationRestrictionType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ConditionAbstractType"
)
@XmlSeeAlso({ProxyRestrictionType.class, AudienceRestrictionType.class, RenewRestrictionType.class, DelegationRestrictionType.class})
public abstract class ConditionAbstractType {
}
