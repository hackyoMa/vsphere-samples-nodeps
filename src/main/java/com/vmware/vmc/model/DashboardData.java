package com.vmware.vmc.model;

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

public final class DashboardData implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private FirewallDashboardStats firewall;
   private SslvpnDashboardStats sslvpn;
   private InterfacesDashboardStats interfaces;
   private LoadBalancerDashboardStats loadBalancer;
   private IpsecDashboardStats ipsec;
   protected final StructValue __dynamicStructureFields;

   public DashboardData() {
      this(createEmptyStructValue());
   }

   protected DashboardData(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public FirewallDashboardStats getFirewall() {
      return this.firewall;
   }

   public void setFirewall(FirewallDashboardStats firewall) {
      this.firewall = firewall;
   }

   public SslvpnDashboardStats getSslvpn() {
      return this.sslvpn;
   }

   public void setSslvpn(SslvpnDashboardStats sslvpn) {
      this.sslvpn = sslvpn;
   }

   public InterfacesDashboardStats getInterfaces() {
      return this.interfaces;
   }

   public void setInterfaces(InterfacesDashboardStats interfaces) {
      this.interfaces = interfaces;
   }

   public LoadBalancerDashboardStats getLoadBalancer() {
      return this.loadBalancer;
   }

   public void setLoadBalancer(LoadBalancerDashboardStats loadBalancer) {
      this.loadBalancer = loadBalancer;
   }

   public IpsecDashboardStats getIpsec() {
      return this.ipsec;
   }

   public void setIpsec(IpsecDashboardStats ipsec) {
      this.ipsec = ipsec;
   }

   public StructType _getType() {
      return StructDefinitions.dashboardData;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("firewall", BindingsUtil.toDataValue(this.firewall, this._getType().getField("firewall")));
      structValue.setField("sslvpn", BindingsUtil.toDataValue(this.sslvpn, this._getType().getField("sslvpn")));
      structValue.setField("interfaces", BindingsUtil.toDataValue(this.interfaces, this._getType().getField("interfaces")));
      structValue.setField("loadBalancer", BindingsUtil.toDataValue(this.loadBalancer, this._getType().getField("loadBalancer")));
      structValue.setField("ipsec", BindingsUtil.toDataValue(this.ipsec, this._getType().getField("ipsec")));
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
      return StructDefinitions.dashboardData;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DashboardData _newInstance(StructValue structValue) {
      return new DashboardData(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dashboardData.getName());
   }

   public static final class Builder {
      private FirewallDashboardStats firewall;
      private SslvpnDashboardStats sslvpn;
      private InterfacesDashboardStats interfaces;
      private LoadBalancerDashboardStats loadBalancer;
      private IpsecDashboardStats ipsec;

      public DashboardData.Builder setFirewall(FirewallDashboardStats firewall) {
         this.firewall = firewall;
         return this;
      }

      public DashboardData.Builder setSslvpn(SslvpnDashboardStats sslvpn) {
         this.sslvpn = sslvpn;
         return this;
      }

      public DashboardData.Builder setInterfaces(InterfacesDashboardStats interfaces) {
         this.interfaces = interfaces;
         return this;
      }

      public DashboardData.Builder setLoadBalancer(LoadBalancerDashboardStats loadBalancer) {
         this.loadBalancer = loadBalancer;
         return this;
      }

      public DashboardData.Builder setIpsec(IpsecDashboardStats ipsec) {
         this.ipsec = ipsec;
         return this;
      }

      public DashboardData build() {
         DashboardData result = new DashboardData();
         result.setFirewall(this.firewall);
         result.setSslvpn(this.sslvpn);
         result.setInterfaces(this.interfaces);
         result.setLoadBalancer(this.loadBalancer);
         result.setIpsec(this.ipsec);
         return result;
      }
   }
}
