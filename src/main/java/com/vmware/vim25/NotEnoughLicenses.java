package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NotEnoughLicenses"
)
@XmlSeeAlso({HostInventoryFull.class, LicenseKeyEntityMismatch.class, VramLimitLicense.class, LicenseExpired.class, LicenseSourceUnavailable.class, InventoryHasStandardAloneHosts.class, VmLimitLicense.class, NoLicenseServerConfigured.class, FailToEnableSPBM.class, LicenseRestricted.class, IncorrectHostInformation.class, InvalidEditionLicense.class, LicenseDowngradeDisallowed.class, InUseFeatureManipulationDisallowed.class, ExpiredFeatureLicense.class})
public class NotEnoughLicenses extends RuntimeFault {
}
