package com.yf.xiaozhiai.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yf.xiaozhiai.pojo.Appointment;

public interface AppointmentService extends IService<Appointment> {
    Appointment getOne(Appointment appointment);
}
