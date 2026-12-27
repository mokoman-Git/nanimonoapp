package com.mokoman.nanimonoapp.feature.member;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/member")
@Controller
public class MemberController {

  @GetMapping
  public String showMembers() {
    return "member";
  }

  @GetMapping("/hinata-yuma")
  public String showHinataYuma() {
    return "member/hinata-yuma";
  }

  @GetMapping("/negishi-purin")
  public String showNegishiPurin() {
    return "member/negishi-purin";
  }

  @GetMapping("/toma-mifuyu")
  public String showTomaMifuyu() {
    return "member/toma-mifuyu";
  }

  @GetMapping("/shion-rinka")
  public String showShionRinka() {
    return "member/shion-rinka";
  }

  @GetMapping("/rinne-neru")
  public String showRinneNeru() {
    return "member/rinne-neru";
  }

  @GetMapping("/asahina-ron")
  public String showAsahinaRon() {
    return "member/asahina-ron";
  }
}
