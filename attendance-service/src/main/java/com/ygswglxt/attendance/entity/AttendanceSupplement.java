package com.ygswglxt.attendance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("attendance_supplement")
public class AttendanceSupplement {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Date attendanceDate;
    private String supplementType; // CHECK_IN, CHECK_OUT
    private Date supplementTime;
    private String reason;
    private String status; // PENDING, APPROVED, REJECTED
    private Long approverId;
    private Date approveTime;
    private String approveRemark;
    private Date createTime;
}

