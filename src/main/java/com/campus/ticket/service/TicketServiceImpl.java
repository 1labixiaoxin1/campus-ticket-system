
package com.campus.ticket.service;

import com.campus.ticket.dto.CreateTicketDTO;
import com.campus.ticket.entity.Ticket;
import com.campus.ticket.entity.User;
import com.campus.ticket.mapper.TicketMapper;
import com.campus.ticket.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {

  private final TicketMapper ticketMapper;
  private final UserMapper userMapper;

  public TicketServiceImpl(
      TicketMapper ticketMapper,
      UserMapper userMapper) {
    this.ticketMapper = ticketMapper;
    this.userMapper = userMapper;
  }

  // 学生创建工单
  @Override
  public Ticket createTicket(CreateTicketDTO dto, String username) {

    User user = userMapper.findByUsername(username);

    if (user == null) {
      throw new IllegalArgumentException("用户不存在");
    }

    Ticket ticket = new Ticket();

    ticket.setTitle(dto.getTitle());
    ticket.setDescription(dto.getDescription());
    ticket.setCategory(dto.getCategory());

    ticket.setPriority(
        dto.getPriority() == null
            ? "MEDIUM"
            : dto.getPriority());

    ticket.setStatus("PENDING");
    ticket.setStudentId(user.getId());
    ticket.setAssigneeId(null);

    ticketMapper.insert(ticket);

    return ticket;
  }

  // 学生查询自己的工单
  @Override
  public List<Ticket> getMyTickets(String username) {

    User user = userMapper.findByUsername(username);

    if (user == null) {
      throw new IllegalArgumentException("用户不存在");
    }

    return ticketMapper.findByStudentId(user.getId());
  }

  // 管理员查询全部工单
  @Override
  public List<Ticket> getAllTickets() {
    return ticketMapper.findAll();
  }

  // 维修人员查询分配给自己的工单
  @Override
  public List<Ticket> getAssignedTickets(String username) {

    // 1. 根据用户名查询维修人员
    User repairer = userMapper.findByUsername(username);

    if (repairer == null) {
      throw new IllegalArgumentException("维修人员不存在");
    }

    // 2. 查询分配给该维修人员的工单
    return ticketMapper.findByAssigneeId(repairer.getId());
  }

  @Override
  public void assignTicket(Long ticketId, String repairerUsername) {

    // 1. 检查工单是否存在
    Ticket ticket = ticketMapper.findById(ticketId);

    if (ticket == null) {
      throw new IllegalArgumentException("工单不存在");
    }

    // 2. 根据用户名查询维修人员
    User repairer = userMapper.findByUsername(repairerUsername);

    if (repairer == null) {
      throw new IllegalArgumentException("维修人员不存在");
    }

    // 3. 检查维修人员角色
    List<String> roles = userMapper.findRolesByUserId(repairer.getId());

    if (!roles.contains("REPAIRER")) {
      throw new IllegalArgumentException("指定用户不是维修人员");
    }

    // 4. 执行数据库更新
    System.out.println("工单ID：" + ticketId);
    System.out.println("维修人员ID：" + repairer.getId());

    int rows = ticketMapper.assignTicket(
        ticketId,
        repairer.getId());
    // 更新后立即重新查询工单
    Ticket updatedTicket = ticketMapper.findById(ticketId);

    System.out.println("更新行数：" + rows);
    System.out.println("更新后的工单ID：" + updatedTicket.getId());
    System.out.println("更新后的维修人员ID：" + updatedTicket.getAssigneeId());
    System.out.println("数据库更新行数：" + rows);

    if (rows != 1) {
      throw new IllegalStateException(
          "工单分配失败，数据库更新行数：" + rows);
    }
  }

  // 维修人员更新工单状态
  @Override
  public void updateTicketStatus(
      Long ticketId,
      String username,
      String status) {

    // 1. 检查状态是否合法
    if (!"IN_PROGRESS".equals(status)
        && !"COMPLETED".equals(status)) {
      throw new IllegalArgumentException("不支持的工单状态");
    }

    // 2. 查询维修人员
    User repairer = userMapper.findByUsername(username);

    if (repairer == null) {
      throw new IllegalArgumentException("维修人员不存在");
    }

    // 3. 查询工单
    Ticket ticket = ticketMapper.findById(ticketId);

    if (ticket == null) {
      throw new IllegalArgumentException("工单不存在");
    }

    // 4. 检查工单是否分配给当前维修人员
    if (!repairer.getId().equals(ticket.getAssigneeId())) {
      throw new IllegalArgumentException("无权修改该工单");
    }

    // 5. 检查状态流转
    if ("IN_PROGRESS".equals(status)
        && !"PENDING".equals(ticket.getStatus())) {
      throw new IllegalArgumentException("只有待处理工单才能进入处理中");
    }

    if ("COMPLETED".equals(status)
        && !"IN_PROGRESS".equals(ticket.getStatus())) {
      throw new IllegalArgumentException("只有处理中工单才能完成");
    }

    // 6. 更新数据库
    int rows = ticketMapper.updateTicketStatus(
        ticketId,
        repairer.getId(),
        status);

    if (rows != 1) {
      throw new IllegalStateException("工单状态更新失败");
    }
  }
}
