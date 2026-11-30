
package com.campus.ticket.controller;

import com.campus.ticket.dto.AssignTicketDTO;
import com.campus.ticket.dto.CreateTicketDTO;
import com.campus.ticket.dto.UpdateTicketStatusDTO;
import com.campus.ticket.entity.Ticket;
import com.campus.ticket.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

  private final TicketService ticketService;

  public TicketController(TicketService ticketService) {
    this.ticketService = ticketService;
  }

  // 学生提交工单
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @PreAuthorize("hasRole('STUDENT')")
  public Map<String, Object> createTicket(
      @Valid @RequestBody CreateTicketDTO dto,
      Authentication authentication) {

    // 从当前登录信息获取用户名
    String username = authentication.getName();

    // 创建工单
    Ticket ticket = ticketService.createTicket(dto, username);

    return Map.of(
        "message", "工单创建成功",
        "ticket", ticket);
  }

  // 学生查询自己的工单
  @GetMapping("/my")
  @PreAuthorize("hasRole('STUDENT')")
  public List<Ticket> getMyTickets(Authentication authentication) {

    String username = authentication.getName();

    return ticketService.getMyTickets(username);
  }

  // 管理员查询全部工单
  @GetMapping("/all")
  @PreAuthorize("hasRole('ADMIN')")
  public List<Ticket> getAllTickets() {

    return ticketService.getAllTickets();
  }

  // 维修人员查询分配给自己的工单
  @GetMapping("/assigned")
  @PreAuthorize("hasRole('REPAIRER')")
  public List<Ticket> getAssignedTickets(
      Authentication authentication) {

    String username = authentication.getName();

    return ticketService.getAssignedTickets(username);
  }

  // 管理员分配工单给维修人员
  @PutMapping("/{ticketId}/assign")
  @PreAuthorize("hasRole('ADMIN')")
  public Map<String, String> assignTicket(
      @PathVariable Long ticketId,
      @Valid @RequestBody AssignTicketDTO dto) {

    ticketService.assignTicket(
        ticketId,
        dto.getRepairerUsername());

    return Map.of("message", "工单分配成功");
  }

  // 维修人员更新工单状态
  @PatchMapping("/{ticketId}/status")
  @PreAuthorize("hasRole('REPAIRER')")
  public Map<String, String> updateTicketStatus(
      @PathVariable Long ticketId,
      @Valid @RequestBody UpdateTicketStatusDTO dto,
      Authentication authentication) {

    String username = authentication.getName();

    ticketService.updateTicketStatus(
        ticketId,
        username,
        dto.getStatus());

    return Map.of("message", "工单状态更新成功");
  }
}
