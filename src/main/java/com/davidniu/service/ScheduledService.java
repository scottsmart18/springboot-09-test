package com.davidniu.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class ScheduledService {
    //在一个特定的时间执行，cron表达式
    //秒 分 时 日 月 周几 年（可选）
    //30 0/5 10,18 * * ? 每天10点和18点，每隔5分钟执行一次
    //0 15 10 ? * 1-6 每月的周一到周六的10点15分执行
    @Scheduled(cron = "0 38 15 * * ?")
    public void hello(){
        System.out.println("hello,你被执行了:"+System.currentTimeMillis());
    }
}
