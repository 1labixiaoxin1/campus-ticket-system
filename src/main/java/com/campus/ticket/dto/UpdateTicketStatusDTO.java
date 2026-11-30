package com.campus.ticket.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UpdateTicketStatusDTO {

  @NotBlank(message = "工单状态不能为空")
  @Pattern(regexp = "IN_PROGRESS|COMPLETED", message = "工单状态只能是 IN_PROGRESS 或 COMPLETED")
  private String status;

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }
}
