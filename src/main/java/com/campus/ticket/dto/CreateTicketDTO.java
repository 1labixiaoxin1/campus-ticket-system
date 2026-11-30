
package com.campus.ticket.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CreateTicketDTO {

  // 工单标题
  @NotBlank(message = "工单标题不能为空")
  @Size(max = 100, message = "工单标题不能超过100个字符")
  private String title;

  // 工单描述
  @NotBlank(message = "工单描述不能为空")
  @Size(max = 2000, message = "工单描述不能超过2000个字符")
  private String description;

  // 工单类别
  @NotBlank(message = "工单类别不能为空")
  @Size(max = 50, message = "工单类别不能超过50个字符")
  private String category;

  // 优先级：LOW、MEDIUM、HIGH
  @Pattern(regexp = "LOW|MEDIUM|HIGH", message = "优先级只能是 LOW、MEDIUM 或 HIGH")
  private String priority = "MEDIUM";

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public String getPriority() {
    return priority;
  }

  public void setPriority(String priority) {
    this.priority = priority;
  }
}
