package pojoDeserialization;

import java.util.List;

public class Courses {
	
	private List<WebAutomation> webAutomation;
	private List<API> api;
	private List<pojoDeserialization.Mobile> Mobile;
	
	public List<WebAutomation> getWebAutomation() {
		return webAutomation;
	}
	public void setWebAutomation(List<WebAutomation> webAutomation) {
		this.webAutomation = webAutomation;
	}
	public List<API> getApi() {
		return api;
	}
	public void setApi(List<API> api) {
		this.api = api;
	}
	public List<Mobile> getMobile() {
		return Mobile;
	}
	public void setMobile(List<pojoDeserialization.Mobile> mobile) {
		Mobile = mobile;
	}
	
}
