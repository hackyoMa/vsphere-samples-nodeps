package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface InstallTypes {
   public static final class InstallSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private InstallTypes.VcsaEmbeddedSpec vcsaEmbedded;
      private InstallTypes.PscSpec psc;
      private RemotePscSpec vcsaExternal;
      private Boolean autoAnswer;
      protected final StructValue __dynamicStructureFields;

      public InstallSpec() {
         this(createEmptyStructValue());
      }

      protected InstallSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public InstallTypes.VcsaEmbeddedSpec getVcsaEmbedded() {
         return this.vcsaEmbedded;
      }

      public void setVcsaEmbedded(InstallTypes.VcsaEmbeddedSpec vcsaEmbedded) {
         this.vcsaEmbedded = vcsaEmbedded;
      }

      public InstallTypes.PscSpec getPsc() {
         return this.psc;
      }

      public void setPsc(InstallTypes.PscSpec psc) {
         this.psc = psc;
      }

      public RemotePscSpec getVcsaExternal() {
         return this.vcsaExternal;
      }

      public void setVcsaExternal(RemotePscSpec vcsaExternal) {
         this.vcsaExternal = vcsaExternal;
      }

      public Boolean getAutoAnswer() {
         return this.autoAnswer;
      }

      public void setAutoAnswer(Boolean autoAnswer) {
         this.autoAnswer = autoAnswer;
      }

      public StructType _getType() {
         return InstallDefinitions.installSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("vcsa_embedded", BindingsUtil.toDataValue(this.vcsaEmbedded, this._getType().getField("vcsa_embedded")));
         structValue.setField("psc", BindingsUtil.toDataValue(this.psc, this._getType().getField("psc")));
         structValue.setField("vcsa_external", BindingsUtil.toDataValue(this.vcsaExternal, this._getType().getField("vcsa_external")));
         structValue.setField("auto_answer", BindingsUtil.toDataValue(this.autoAnswer, this._getType().getField("auto_answer")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return InstallDefinitions.installSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static InstallTypes.InstallSpec _newInstance(StructValue structValue) {
         return new InstallTypes.InstallSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(InstallDefinitions.installSpec.getName());
      }

      public static final class Builder {
         private InstallTypes.VcsaEmbeddedSpec vcsaEmbedded;
         private InstallTypes.PscSpec psc;
         private RemotePscSpec vcsaExternal;
         private Boolean autoAnswer;

         public InstallTypes.InstallSpec.Builder setVcsaEmbedded(InstallTypes.VcsaEmbeddedSpec vcsaEmbedded) {
            this.vcsaEmbedded = vcsaEmbedded;
            return this;
         }

         public InstallTypes.InstallSpec.Builder setPsc(InstallTypes.PscSpec psc) {
            this.psc = psc;
            return this;
         }

         public InstallTypes.InstallSpec.Builder setVcsaExternal(RemotePscSpec vcsaExternal) {
            this.vcsaExternal = vcsaExternal;
            return this;
         }

         public InstallTypes.InstallSpec.Builder setAutoAnswer(Boolean autoAnswer) {
            this.autoAnswer = autoAnswer;
            return this;
         }

         public InstallTypes.InstallSpec build() {
            InstallTypes.InstallSpec result = new InstallTypes.InstallSpec();
            result.setVcsaEmbedded(this.vcsaEmbedded);
            result.setPsc(this.psc);
            result.setVcsaExternal(this.vcsaExternal);
            result.setAutoAnswer(this.autoAnswer);
            return result;
         }
      }
   }

   public static final class PscSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private StandalonePscSpec standalone;
      private ReplicatedPscSpec replicated;
      private boolean ceipEnabled;
      protected final StructValue __dynamicStructureFields;

      public PscSpec() {
         this(createEmptyStructValue());
      }

      protected PscSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public StandalonePscSpec getStandalone() {
         return this.standalone;
      }

      public void setStandalone(StandalonePscSpec standalone) {
         this.standalone = standalone;
      }

      public ReplicatedPscSpec getReplicated() {
         return this.replicated;
      }

      public void setReplicated(ReplicatedPscSpec replicated) {
         this.replicated = replicated;
      }

      public boolean getCeipEnabled() {
         return this.ceipEnabled;
      }

      public void setCeipEnabled(boolean ceipEnabled) {
         this.ceipEnabled = ceipEnabled;
      }

      public StructType _getType() {
         return InstallDefinitions.pscSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("standalone", BindingsUtil.toDataValue(this.standalone, this._getType().getField("standalone")));
         structValue.setField("replicated", BindingsUtil.toDataValue(this.replicated, this._getType().getField("replicated")));
         structValue.setField("ceip_enabled", BindingsUtil.toDataValue(this.ceipEnabled, this._getType().getField("ceip_enabled")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return InstallDefinitions.pscSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static InstallTypes.PscSpec _newInstance(StructValue structValue) {
         return new InstallTypes.PscSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(InstallDefinitions.pscSpec.getName());
      }

      public static final class Builder {
         private StandalonePscSpec standalone;
         private ReplicatedPscSpec replicated;
         private boolean ceipEnabled;

         public Builder(boolean ceipEnabled) {
            this.ceipEnabled = ceipEnabled;
         }

         public InstallTypes.PscSpec.Builder setStandalone(StandalonePscSpec standalone) {
            this.standalone = standalone;
            return this;
         }

         public InstallTypes.PscSpec.Builder setReplicated(ReplicatedPscSpec replicated) {
            this.replicated = replicated;
            return this;
         }

         public InstallTypes.PscSpec build() {
            InstallTypes.PscSpec result = new InstallTypes.PscSpec();
            result.setStandalone(this.standalone);
            result.setReplicated(this.replicated);
            result.setCeipEnabled(this.ceipEnabled);
            return result;
         }
      }
   }

   public static final class VcsaEmbeddedSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private StandaloneSpec standalone;
      private ReplicatedSpec replicated;
      private boolean ceipEnabled;
      protected final StructValue __dynamicStructureFields;

      public VcsaEmbeddedSpec() {
         this(createEmptyStructValue());
      }

      protected VcsaEmbeddedSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public StandaloneSpec getStandalone() {
         return this.standalone;
      }

      public void setStandalone(StandaloneSpec standalone) {
         this.standalone = standalone;
      }

      public ReplicatedSpec getReplicated() {
         return this.replicated;
      }

      public void setReplicated(ReplicatedSpec replicated) {
         this.replicated = replicated;
      }

      public boolean getCeipEnabled() {
         return this.ceipEnabled;
      }

      public void setCeipEnabled(boolean ceipEnabled) {
         this.ceipEnabled = ceipEnabled;
      }

      public StructType _getType() {
         return InstallDefinitions.vcsaEmbeddedSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("standalone", BindingsUtil.toDataValue(this.standalone, this._getType().getField("standalone")));
         structValue.setField("replicated", BindingsUtil.toDataValue(this.replicated, this._getType().getField("replicated")));
         structValue.setField("ceip_enabled", BindingsUtil.toDataValue(this.ceipEnabled, this._getType().getField("ceip_enabled")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return InstallDefinitions.vcsaEmbeddedSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static InstallTypes.VcsaEmbeddedSpec _newInstance(StructValue structValue) {
         return new InstallTypes.VcsaEmbeddedSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(InstallDefinitions.vcsaEmbeddedSpec.getName());
      }

      public static final class Builder {
         private StandaloneSpec standalone;
         private ReplicatedSpec replicated;
         private boolean ceipEnabled;

         public Builder(boolean ceipEnabled) {
            this.ceipEnabled = ceipEnabled;
         }

         public InstallTypes.VcsaEmbeddedSpec.Builder setStandalone(StandaloneSpec standalone) {
            this.standalone = standalone;
            return this;
         }

         public InstallTypes.VcsaEmbeddedSpec.Builder setReplicated(ReplicatedSpec replicated) {
            this.replicated = replicated;
            return this;
         }

         public InstallTypes.VcsaEmbeddedSpec build() {
            InstallTypes.VcsaEmbeddedSpec result = new InstallTypes.VcsaEmbeddedSpec();
            result.setStandalone(this.standalone);
            result.setReplicated(this.replicated);
            result.setCeipEnabled(this.ceipEnabled);
            return result;
         }
      }
   }
}
