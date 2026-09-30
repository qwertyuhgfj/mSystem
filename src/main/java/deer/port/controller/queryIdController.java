package deer.port.controller;
import deer.port.dataclass.GameUser;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Objects;
@Slf4j
@RestController
public class queryIdController {
    @RequestMapping("/id/{id}")
    public GameUser test(@PathVariable String id) {
        return queryId(id);
    }
    public GameUser queryId(@PathVariable String id) {
        String url = "https://robertsspaceindustries.com/en/citizens/" +id;
        if (id == null || id.isEmpty()){
            return null;
        }

        try {
            // 1. 发送请求并模拟浏览器 Header
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .timeout(10000)
                    .get();

            // 2. 解析数据 (使用 CSS 选择器)
            // 获取 Moniker (显示名称)
            String moniker = doc.selectXpath("//div[@class='profile left-col']//p[2]//strong[1]").text();
            String img = doc.selectXpath("//div[@class='profile left-col']//div[@class='thumb']//img").attr("src");

            // 获取 Enlisted (入坑日期)
            String enlisted = doc.selectXpath("(//div[@class='left-col']//div//p[@class='entry']//strong)[1]").text();

            // 获取 Location
            String location = doc.selectXpath("(//div[@class='left-col']//div//p[@class='entry']//strong)[2]").text();

            // 获取所属组织
            String orgName = doc.selectXpath("//div[@class='info']//p[@class='entry']//a").text();
            String orgPhotoPath = doc.selectXpath("//a[normalize-space()='']//img").attr("src");
            String position = doc.selectXpath("(//div[@class='info']//p[@class='entry'])[6]//strong").text();

            // 3. 打印结果
            log.info("=== 星际公民个人信息 ===");
            log.info("Handle: {}", id);
            log.info("显示名称 (Moniker): {}", moniker);
            log.info("入坑时间 (Enlisted): {}", enlisted);
            log.info("所在地 (Location): {}", location);
            log.info("所属组织: {}", orgName);
            log.info("职位: {}", position);
            log.info("==========================");
            if(!img.startsWith("https://cdn.robertsspaceindustries.com/")){
                img = "https://robertsspaceindustries.com/"+img;
                log.info("头像: {}", img);
            }
            if (!orgPhotoPath.startsWith("https://cdn.robertsspaceindustries.com") && !orgPhotoPath.isEmpty()) {
                orgPhotoPath = "https://robertsspaceindustries.com/"+orgPhotoPath;
            } else if (orgPhotoPath.isEmpty()) {
                orgPhotoPath = "https://cdn.robertsspaceindustries.com/static/images/organization/public-orgs-thumb-redacted-bg.png";
            }
            if (orgName.isEmpty()){
                orgName = "舰队已隐藏";
                position = "舰队已隐藏";
            }
            return new GameUser(id, moniker, img, enlisted, location, orgName, orgPhotoPath, position);


        } catch (IOException e) {
            System.err.println("抓取失败: " + e.getMessage());
            return null;
            // 如果返回 403，通常是触发了 Cloudflare 防护
        }

    }
}
