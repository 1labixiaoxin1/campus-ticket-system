
package com.campus.ticket.mapper;

import com.campus.ticket.entity.Ticket;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface TicketMapper {

    // 创建工单
    @Insert("""
            INSERT INTO tickets
            (title, description, category, priority, status,
             student_id, assignee_id)
            VALUES
            (#{title}, #{description}, #{category}, #{priority},
             #{status}, #{studentId}, #{assigneeId})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Ticket ticket);

    // 根据工单 ID 查询
    @Select("""
            SELECT * FROM tickets
            WHERE id = #{id}
            """)
    Ticket findById(@Param("id") Long id);

    // 查询某个学生提交的全部工单
    @Select("""
            SELECT * FROM tickets
            WHERE student_id = #{studentId}
            ORDER BY created_at DESC
            """)
    List<Ticket> findByStudentId(
            @Param("studentId") Long studentId);

    // 管理员查询全部工单
    @Select("""
            SELECT * FROM tickets
            ORDER BY created_at DESC
            """)
    List<Ticket> findAll();

    // 管理员分配工单给维修人员
    @Update("""
            UPDATE tickets
            SET assignee_id = #{repairerId},
                updated_at = CURRENT_TIMESTAMP
            WHERE id = #{ticketId}
            """)
    int assignTicket(
            @Param("ticketId") Long ticketId,
            @Param("repairerId") Long repairerId);

    // 查询分配给某个维修人员的工单
    @Select("""
            SELECT * FROM tickets
            WHERE assignee_id = #{repairerId}
            ORDER BY created_at DESC
            """)
    List<Ticket> findByAssigneeId(
            @Param("repairerId") Long repairerId);

    // 维修人员更新工单状态
    @Update("""
            UPDATE tickets
            SET status = #{status},
                updated_at = CURRENT_TIMESTAMP
            WHERE id = #{ticketId}
              AND assignee_id = #{repairerId}
            """)
    int updateTicketStatus(
            @Param("ticketId") Long ticketId,
            @Param("repairerId") Long repairerId,
            @Param("status") String status);
}
