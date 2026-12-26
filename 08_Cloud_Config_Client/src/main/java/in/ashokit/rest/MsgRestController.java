package in.ashokit.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope //Whenever we change the value in the properties file in GitHub repo, we need to refresh the application to get the updated value. So we need to add this annotation.
public class MsgRestController {

	@Value("${msg}") //Which is used to read the value from properties file, which is available in the GitHub repo. So we need to register with the Config server.
	private String msg;
	
	@GetMapping("/msg")
	public String getMsg() {
		return msg;
	}
}
