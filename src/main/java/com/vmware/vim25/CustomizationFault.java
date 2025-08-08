package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationFault"
)
@XmlSeeAlso({IpHostnameGeneratorError.class, CannotDecryptPasswords.class, LinuxVolumeNotClean.class, VolumeEditorError.class, UnexpectedCustomizationFault.class, MissingLinuxCustResources.class, NicSettingMismatch.class, CustomizationPending.class, NoDisksToCustomize.class, MissingWindowsCustResources.class, MountError.class, UncustomizableGuest.class})
public class CustomizationFault extends VimFault {
}
