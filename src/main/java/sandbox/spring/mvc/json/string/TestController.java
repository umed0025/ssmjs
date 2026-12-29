package sandbox.spring.mvc.json.string;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

/** 受け取った JSON 文字列をそのまま返す。2つの API の違いは produces の有無だけ。 */
@Controller
public class TestController {

	private static final Logger log = LoggerFactory.getLogger(TestController.class);

	/**
	 * 文字化けする例。Accept で形式を絞らずに呼ぶと、String の既定の文字コード
	 * ISO-8859-1 で返り、日本語が ? になる。
	 */
	@PostMapping("/test/ng")
	@ResponseBody
	public String ng(@RequestBody String inputdata) {
		log.info(inputdata);
		return inputdata;
	}

	/** 文字化けしない例。 */
	@PostMapping(value = "/test/ok", produces = "application/json;charset=UTF-8")
	@ResponseBody
	public String ok(@RequestBody String inputdata) {
		log.info(inputdata);
		return inputdata;
	}
}
