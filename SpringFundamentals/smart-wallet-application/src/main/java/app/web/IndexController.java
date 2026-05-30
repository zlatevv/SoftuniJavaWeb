package app.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/")
public class IndexController {
    @GetMapping
    public String index() {
        return "index";
    }


    // Additional Tasks
    @GetMapping("/reports")
    public ModelAndView getReportsPage() {
        return new ModelAndView("reports");
    }

    @GetMapping("/transactions")
    public ModelAndView getTransactionsPage() {
        return new ModelAndView("transactions");
    }

    // Subscriptions
    @GetMapping("/subscriptions/history")
    public ModelAndView getSubscriptionsHistoryPage() {
        return new ModelAndView("subscription-history");
    }

    @GetMapping("/subscriptions")
    public ModelAndView getUpgradePage() {
        return new ModelAndView("upgrade");
    }

    // Wallets
    @GetMapping("/wallets")
    public ModelAndView getWalletsPage() {
        return new ModelAndView("wallets");
    }
}
