
package com.campus.ticket.service;

import java.util.List;

import com.campus.ticket.dto.CreateTicketDTO;
import com.campus.ticket.entity.Ticket;

public interface TicketService {

  // 学生创建工单
  Ticket createTicket(CreateTicketDTO dto, String username);

  // 学生查询自己的工单
  List<Ticket> getMyTickets(String username);

  // 管理员查询全部工单
  List<Ticket> getAllTickets();

  // 管理员分配工单给维修人员
  void assignTicket(Long ticketId, String repairerUsername);

  // 维修人员查询分配给自己的工单
  List<Ticket> getAssignedTickets(String username);

  // 维修人员更新工单状态
  void updateTicketStatus(Long ticketId, String username, String status);
}