package vmware.samples.appliance.localaccounts;

import com.vmware.appliance.LocalAccounts;
import com.vmware.appliance.LocalAccountsTypes;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class LocalAccountWorkflow extends SamplesAbstractBase {
   private LocalAccounts laServiceApiStub;
   private String user;
   private Long days_after_passwd_exp;
   private Long max_days;
   private Long min_days;
   private Long warn_days;
   private Boolean enabled;
   private Boolean password_Expires;
   private Boolean inactiveAftrPasswdExpired;
   private String fullName;
   private String email;
   private String old_Password;
   private String userPassword;
   private String[] userRoles;
   private String password_Expires_At;
   private LocalAccountsTypes.Config laConfig;
   private LocalAccountsTypes.UpdateConfig laUpdateConfig;
   public static final String ROLE_ADMIN = "admin";
   public static final String ROLE_SUPERADMIN = "superAdmin";
   public static final String UPDATE_EMAIL = "update@test.com";
   public static final String UPDATE_FULL_NAME = "Updated_full_name";
   public static final String USER_NAME = "user_name";
   public static final String USER_PASSWD = "user_pwd";
   public static final String USER_ROLES = "user_roles";
   public static final String DAYS_AFTR_PASSWD_EXPIRES = "days_after_passwd_exp";
   public static final String USER_EMAIL = "usr_email";
   public static final String USER_ACCNT_ENABLED = "usraccnt_enabled";
   public static final String USER_FULL_NAME = "usr_fullname";
   public static final String USER_INACTIVE = "usr_inactive_afterPwd_expired";
   public static final String MAX_DAYS = "max_days";
   public static final String MIN_DAYS = "min_days";
   public static final String WARN_DAYS = "warn_days";
   public static final String OLD_PASSWD = "old_password";
   public static final String PASSWD_EXPIRES = "password_expires";
   public static final String PASSWD_EXPIRES_AT = "password_expires_at";
   public static final String DEFAULT_USER_ROLES = "operator";
   public static final String DEFAULT_DAYS_AFTR_PASSWD_EXPIRES = "10";
   public static final String DEFAULT_USER_EMAIL = "usr_email@test.com";
   public static final String DEFAULT_USER_ACCNT_ENABLED = "false";
   public static final String DEFAULT_USER_FULL_NAME = "test_user_def";
   public static final String DEFAULT_USER_INACTIVE = "false";
   public static final String DEFAULT_MAX_DAYS = "70";
   public static final String DEFAULT_MIN_DAYS = "10";
   public static final String DEFAULT_WARN_DAYS = "30";
   public static final String DEFAULT_OLD_PASSWD = "Pass123";
   public static final String DEFAULT_PASSWD_EXPIRES = "false";
   public static final String DEFAULT_PASSWD_EXPIRES_AT = "1/1/28";

   protected void setup() throws Exception {
      this.laServiceApiStub = (LocalAccounts)this.vapiAuthHelper.getStubFactory().createStub(LocalAccounts.class, this.sessionStubConfig);
      this.laConfig = new LocalAccountsTypes.Config();
      this.laUpdateConfig = new LocalAccountsTypes.UpdateConfig();
   }

   protected void run() throws Exception {
      System.out.println("#### Example: Step1-Creating users");
      this.laConfig.setPassword(this.old_Password.toCharArray());
      this.laConfig.setRoles(Arrays.asList(this.userRoles));
      this.laServiceApiStub.create(this.user, this.laConfig);
      System.out.println("\n#### Example: List Users \n" + this.laServiceApiStub.list());
      System.out.println("\n#### Example:Get user details \n" + this.laServiceApiStub.get(this.user));
      DateFormat formatter = new SimpleDateFormat("MM/dd/yy");
      Calendar cal = Calendar.getInstance();
      cal.setTime(formatter.parse(this.password_Expires_At));
      System.out.println("\n#### Example: Step2-Setting user attributes");
      this.laConfig.setOldPassword(this.old_Password.toCharArray());
      this.laConfig.setDaysAfterPasswordExpiration(this.days_after_passwd_exp);
      this.laConfig.setEmail(this.email);
      this.laConfig.setEnabled(this.enabled);
      this.laConfig.setFullName(this.fullName);
      this.laConfig.setInactiveAfterPasswordExpiration(this.inactiveAftrPasswdExpired);
      this.laConfig.setMaxDaysBetweenPasswordChange(this.max_days);
      this.laConfig.setMinDaysBetweenPasswordChange(this.min_days);
      this.laConfig.setPassword(this.userPassword.toCharArray());
      this.laConfig.setPasswordExpires(this.password_Expires);
      this.laConfig.setRoles(Arrays.asList("admin"));
      this.laConfig.setWarnDaysBeforePasswordExpiration(this.warn_days);
      this.laServiceApiStub.set(this.user, this.laConfig);
      System.out.println("\nUser details \n" + this.laServiceApiStub.get(this.user));
      System.out.println("\n#### Example: Step3-Updating user attributes");
      this.laUpdateConfig.setRoles(Arrays.asList("superAdmin"));
      this.laUpdateConfig.setEnabled(true);
      this.laUpdateConfig.setPasswordExpires(true);
      this.laUpdateConfig.setPasswordExpiresAt(cal);
      this.laUpdateConfig.setInactiveAfterPasswordExpiration(true);
      this.laUpdateConfig.setEmail("update@test.com");
      this.laUpdateConfig.setFullName("Updated_full_name");
      this.laServiceApiStub.update(this.user, this.laUpdateConfig);
      System.out.println("\nUser details \n" + this.laServiceApiStub.get(this.user));
   }

   public void cleanup() throws Exception {
      System.out.println("\n#### Example: Step4-Delete User");
      this.laServiceApiStub.delete(this.user);
      System.out.println("#### Example: List Users \n" + this.laServiceApiStub.list());
   }

   public static void main(String[] args) throws Exception {
      (new LocalAccountWorkflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option usrNameOption = Option.builder().longOpt("user_name").desc("REQUIRED: Specify username").argName("USER_NAME").required(true).hasArg().build();
      Option usrPasswordOption = Option.builder().longOpt("user_pwd").desc("REQUIRED: Specify user password").argName("USER_PWD").required(true).hasArg().build();
      Option usrRoles = Option.builder().longOpt("user_roles").desc("OPTIONAL: Comma seperated list of roles ,valid roles are operator, admin, superAdmin").argName("USER_ROLES").required(false).hasArg().valueSeparator(',').build();
      Option daysAfterPasswordExpiration = Option.builder().longOpt("days_after_passwd_exp").desc("OPTIONAL: Number of days after password expiration before the account will be locked").argName("DAYS_AFTER_PASSWD_EXPIRATION").required(false).hasArg().build();
      Option usrEmail = Option.builder().longOpt("usr_email").desc("OPTIONAL: Email address of the local account").argName("USR_EMAIL").required(false).hasArg().build();
      Option usrEnabled = Option.builder().longOpt("usraccnt_enabled").desc("OPTIONAL: Indicates if the sepcific user account is enabled.By default it is enabled ,set false to disable the account").argName("USR_ACCNT_ENABLED").required(false).hasArg().build();
      Option usrFullName = Option.builder().longOpt("usr_fullname").desc("OPTIONAL: Full name of the user").argName("USR_FULL_NAME").required(false).hasArg().build();
      Option usrInactive = Option.builder().longOpt("usr_inactive_afterPwd_expired").desc("OPTIONAL: if the account will be locked after password expiration").argName("USR_INACTIVE_AFTR_EXPIRY").required(false).hasArg().build();
      Option maxDaysBwPasswdChange = Option.builder().longOpt("max_days").desc("OPTIONAL: Maximum number of days between password change,if not specifed will pick up from /etc/login.defs").argName("MAX_DAYS_PASSWD_CHANGE").required(false).hasArg().build();
      Option minDaysBwPasswdChange = Option.builder().longOpt("min_days").desc("OPTIONAL: Minimum number of days between password change,if not specifed will pick up from /etc/login.defs ").argName("MIN_DAYS_PASSWD_CHANGE").required(false).hasArg().build();
      Option warnDaysBwPasswdChange = Option.builder().longOpt("warn_days").desc("OPTIONAL: Number of days of warning before password expires,if not specifed will pick up from /etc/login.defs ").argName("WARN_DAYS_PASSWD_CHANGE").required(false).hasArg().build();
      Option oldPassword = Option.builder().longOpt("old_password").desc("OPTIONAL:  Old password of the user (required in case of the password change, not required if superAdmin user changes the password of the other.").argName("OLD_PASSWD").required(false).hasArg().build();
      Option passwordExpires = Option.builder().longOpt("password_expires").desc("OPTIONAL: Indicates if the account passsword expires and needs to be reset.By default it expires after 60days,this can be disabled by settting to false and then password never expires for the account").argName("PASS_EXPIRES").required(false).hasArg().build();
      Option passwordExpiresAt = Option.builder().longOpt("password_expires_at").desc("OPTIONAL: Date when the account's password will expire").argName("PASSWD_EXPIRES_AT").required(false).hasArg().build();
      List<Option> optionList = Arrays.asList(usrNameOption, usrPasswordOption, usrRoles, daysAfterPasswordExpiration, usrEmail, usrEnabled, usrFullName, usrInactive, maxDaysBwPasswdChange, minDaysBwPasswdChange, warnDaysBwPasswdChange, oldPassword, passwordExpiresAt, passwordExpires);
      super.parseArgs(optionList, args);
      this.user = (String)this.parsedOptions.get("user_name");
      this.userPassword = (String)this.parsedOptions.get("user_pwd");
      if (this.isOptionPassed("user_roles")) {
         this.userRoles = (String[])this.parsedOptions.get("user_roles").toString().split(",");
      } else {
         this.userRoles = "operator".split(",");
      }

      if (this.isOptionPassed("days_after_passwd_exp")) {
         this.days_after_passwd_exp = Long.valueOf(this.parsedOptions.get("days_after_passwd_exp").toString());
      } else {
         this.days_after_passwd_exp = Long.valueOf("10".toString());
      }

      if (this.isOptionPassed("usr_email")) {
         this.email = (String)this.parsedOptions.get("usr_email");
      } else {
         this.email = "usr_email@test.com";
      }

      if (this.isOptionPassed("usraccnt_enabled")) {
         this.enabled = Boolean.valueOf(this.parsedOptions.get("usraccnt_enabled").toString());
      } else {
         this.enabled = Boolean.valueOf("false");
      }

      if (this.isOptionPassed("usr_fullname")) {
         this.fullName = (String)this.parsedOptions.get("usr_fullname");
      } else {
         this.fullName = "test_user_def";
      }

      if (this.isOptionPassed("usr_inactive_afterPwd_expired")) {
         this.inactiveAftrPasswdExpired = Boolean.valueOf(this.parsedOptions.get("usr_inactive_afterPwd_expired").toString());
      } else {
         this.inactiveAftrPasswdExpired = Boolean.valueOf("false");
      }

      if (this.isOptionPassed("max_days")) {
         this.max_days = Long.valueOf(this.parsedOptions.get("max_days").toString());
      } else {
         this.max_days = Long.valueOf("70");
      }

      if (this.isOptionPassed("min_days")) {
         this.min_days = Long.valueOf(this.parsedOptions.get("min_days").toString());
      } else {
         this.min_days = Long.valueOf("10");
      }

      if (this.isOptionPassed("warn_days")) {
         this.warn_days = Long.valueOf(this.parsedOptions.get("warn_days").toString());
      } else {
         this.warn_days = Long.valueOf("30");
      }

      if (this.isOptionPassed("old_password")) {
         this.old_Password = (String)this.parsedOptions.get("old_password");
      } else {
         this.old_Password = this.userPassword;
      }

      if (this.isOptionPassed("password_expires")) {
         this.password_Expires = Boolean.valueOf(this.parsedOptions.get("password_expires").toString());
      } else {
         this.password_Expires = Boolean.valueOf("false");
      }

      if (this.isOptionPassed("password_expires_at")) {
         this.password_Expires_At = (String)this.parsedOptions.get("password_expires_at");
      } else {
         this.password_Expires_At = "1/1/28";
      }

   }

   private boolean isOptionPassed(String option) {
      return this.parsedOptions.containsKey(option) && this.parsedOptions.get(option) != null;
   }
}
