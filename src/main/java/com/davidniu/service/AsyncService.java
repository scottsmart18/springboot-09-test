package com.davidniu.service;
import org.springframework.stereotype.Service;
import org.springframework.scheduling.annotation.Async;

@Service
public class AsyncService {
    @Async
    public void hello() {

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("数据正在处理中......");
    }
}
