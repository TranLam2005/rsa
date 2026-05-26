package com.project.rsa.controller;

import com.project.rsa.dto.response.RsaResult;
import com.project.rsa.dto.response.SignatureResult;
import com.project.rsa.service.RsaService;
import com.project.rsa.service.RsaSignatureService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RsaController {

    private final RsaService rsaService;

    private final RsaSignatureService rsaSignatureService;

    public RsaController(RsaService rsaService,  RsaSignatureService rsaSignatureService) {
        this.rsaService = rsaService;
        this.rsaSignatureService = rsaSignatureService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("p", "");
        model.addAttribute("q", "");
        return "pages/home";
    }

    @PostMapping("/generate-key")
    public String generateKey(
            @RequestParam("p") int p,
            @RequestParam("q") int q,
            Model model
    ) {
        try {
            RsaResult result = rsaService.generateKey(p, q);

            model.addAttribute("p", p);
            model.addAttribute("q", q);
            model.addAttribute("e", result.getE());
            model.addAttribute("d", result.getD());
            model.addAttribute("n", result.getN());
            model.addAttribute("phi", result.getPhi());

        } catch (Exception ex) {
            model.addAttribute("p", p);
            model.addAttribute("q", q);
            model.addAttribute("error", ex.getMessage());
        }

        return "pages/home";
    }

    @GetMapping("/sign")
    public String signPage(Model model) {
        return "pages/sign";
    }

    @PostMapping("/sign-text")
    public String signText(
            @RequestParam("plainText") String plainText,
            @RequestParam("d") int d,
            @RequestParam("n") int n,
            Model model
    ) {
        try {
            SignatureResult result = rsaSignatureService.signText(plainText, d, n);

            model.addAttribute("plainText", plainText);
            model.addAttribute("d", d);
            model.addAttribute("n", n);
            model.addAttribute("hashValue", result.getHashHex());
            model.addAttribute("hashNumber", result.getHashNumber());
            model.addAttribute("signature", result.getSignature());
            model.addAttribute("message", "Ký thành công!");

        } catch (Exception ex) {
            model.addAttribute("plainText", plainText);
            model.addAttribute("d", d);
            model.addAttribute("n", n);
            model.addAttribute("error", ex.getMessage());
        }

        return "sign";
    }
}