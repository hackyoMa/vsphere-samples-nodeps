package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DiagnosticManagerLogHeader",
   propOrder = {"lineStart", "lineEnd", "lineText"}
)
public class DiagnosticManagerLogHeader extends DynamicData {
   protected int lineStart;
   protected int lineEnd;
   protected List<String> lineText;

   public int getLineStart() {
      return this.lineStart;
   }

   public void setLineStart(int var1) {
      this.lineStart = var1;
   }

   public int getLineEnd() {
      return this.lineEnd;
   }

   public void setLineEnd(int var1) {
      this.lineEnd = var1;
   }

   public List<String> getLineText() {
      if (this.lineText == null) {
         this.lineText = new ArrayList();
      }

      return this.lineText;
   }
}
