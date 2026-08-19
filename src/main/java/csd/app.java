package csd;

public class app {
	import java.util.ResourceBundle; {
		public int userLogin(String in_user,String in_pwd)
		{
			ResourceBundle rb=ResourceBundle.getBundle("sjcit");
			String userName=rb.getString("username");
			String password=rb.getString("password");
			if(in_user.equals(username)&& in_pwd.euals(password))
				return 1;
			else return 0;
		}

	}

}
