package com.kilka.aipage.controller;

import com.kilka.aipage.service.ServiceAi;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@AllArgsConstructor
public class AiController {
    private ServiceAi serviceAi;

    @GetMapping("/index")
    public String index(){
        return "index";
    }

    @PostMapping("/submit-goal")
    public String processGoal(@RequestParam String topic, RedirectAttributes redirectAttributes) {
        //RedirectAttributes чтобы при перенаправлении ответ не терялся(живет до след запроса)

        //QWEN пояснение
        //    Вы отправляете форму → генерируется ответ → вы «прячете» его во flash,
        //    Затем говорите браузеру: "перейди на /answer",
        //    Браузер делает новый запрос к /answer,
        //    Spring достаёт recommendation из flash и кладёт его в модель,
        //    Thymeleaf в answer.html видит ${recommendation} и показывает его.

        String recommendation = serviceAi.generate(topic);

        redirectAttributes.addFlashAttribute("recommendation", recommendation);
        return "redirect:/answer";
    }

    @GetMapping("/answer")
    public String answer() {
        return "answer";
    }
}
