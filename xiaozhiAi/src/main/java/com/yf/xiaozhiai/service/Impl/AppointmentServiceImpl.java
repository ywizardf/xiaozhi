package com.yf.xiaozhiai.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yf.xiaozhiai.mapper.AppointmentMapper;
import com.yf.xiaozhiai.pojo.Appointment;
import com.yf.xiaozhiai.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppointmentServiceImpl extends ServiceImpl<AppointmentMapper, Appointment> implements AppointmentService {
    @Autowired
    private AppointmentMapper appointmentMapper;

    public Appointment getOne(Appointment appointment){
        LambdaQueryWrapper queryWrapper = new LambdaQueryWrapper<Appointment>()
                .eq(Appointment::getIdCard, appointment.getIdCard())
                .eq(Appointment::getUsername, appointment.getUsername())
                .eq(Appointment::getDepartment,appointment.getDepartment())
                .eq(Appointment::getDate,appointment.getDate())//预约日期
                .eq(Appointment::getTime,appointment.getTime());//预约时间（上午，下午）
        return appointmentMapper.selectOne(queryWrapper);
    }
}
