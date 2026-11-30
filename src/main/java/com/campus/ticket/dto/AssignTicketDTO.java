
package com.campus.ticket.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AssignTicketDTO {

  // 被分配工单的维修人员用户名
  @NotBlank(message = "维修人员用户名不能为空")
  @Size(max = 50, message = "用户名不能超过50个字符")
  private String repairerUsername;

  public String getRepairerUsername() {
    return repairerUsername;
  }

  public void setRepairerUsername(String repairerUsername) {
    this.repairerUsername = repairerUsername;
  }
}
