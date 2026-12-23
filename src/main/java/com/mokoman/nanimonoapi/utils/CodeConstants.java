package com.mokoman.nanimonoapi.utils;

import java.util.Arrays;
import java.util.List;
import lombok.Getter;

public class CodeConstants {

  public enum MemberColor {
    YELLOW("黄色"),
    BLUE("青色"),
    LIGHT_BLUE("水色"),
    PINK("ピンク色"),
    PURPLE("紫色"),
    ORANGE("オレンジ色");

    @Getter
    private String label;

    public List<String> getAllLabel() {
      return Arrays.stream(values()).map(t -> t.getLabel()).toList();
    }

    private MemberColor(String label) {
      this.label = label;
    }
  }
}
