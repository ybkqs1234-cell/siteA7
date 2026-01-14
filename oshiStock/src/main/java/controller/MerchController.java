package controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import entity.Merchandise;
import service.MerchandiseService;

@Controller
public class MerchController {
    private MerchandiseService merchService = new MerchandiseService();
    private Long currentUserId = 1L; // 简化：默认登录用户ID=1

    // 跳转到添加周边页
    @GetMapping("/merch/add")
    public String addMerch() {
        return "merch-add";
    }

    // 处理添加周边提交
    @PostMapping("/merch/add")
    public ModelAndView doAddMerch(
            @RequestParam String name,
            @RequestParam String type,
            @RequestParam int status,
            @RequestParam String condition) {
        ModelAndView mav = new ModelAndView("index");
        Merchandise.Status merchStatus = switch (status) {
            case 2 -> Merchandise.Status.EXCHANGEABLE;
            case 3 -> Merchandise.Status.WANTED;
            default -> Merchandise.Status.OWNED;
        };
        String msg = merchService.addMerchandise(name, type, merchStatus, condition, currentUserId);
        mav.addObject("msg", msg);
        return mav;
    }

    // 跳转到我的周边页
    @GetMapping("/merch/my")
    public ModelAndView myMerch() {
        ModelAndView mav = new ModelAndView("merch-my");
        mav.addObject("merchList", merchService.getMerchListByUserId(currentUserId));
        return mav;
    }
}