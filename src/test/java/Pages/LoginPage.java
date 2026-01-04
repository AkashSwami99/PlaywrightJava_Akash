package Pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	
	private Page page;
	private final String usernameTextBox = "input[name='username']";
	private final String passwordTextBox = "input[name='password']";
	private final String loginButton = "button[type='submit']";

	public LoginPage(Page page) {
		this.page = page;
	}
	public void addUsername(String username) {
		page.fill(usernameTextBox, username);
	}
	public void addPassword(String Password) {
		page.fill(passwordTextBox, Password);
	}
	public void ClickLoginButton () {
		page.click(loginButton);
	}
	public void login(String username, String Password) {
		
		page.fill(usernameTextBox, username);
		page.fill(passwordTextBox, Password);
		page.click(loginButton);
	}
}
