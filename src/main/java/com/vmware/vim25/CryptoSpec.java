package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CryptoSpec"
)
@XmlSeeAlso({CryptoSpecDeepRecrypt.class, CryptoSpecEncrypt.class, CryptoSpecShallowRecrypt.class, CryptoSpecDecrypt.class, CryptoSpecNoOp.class})
public class CryptoSpec extends DynamicData {
}
