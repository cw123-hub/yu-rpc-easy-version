package com.yupi.example.provider;


import com.yupi.example.common.service.UserService;
import com.yupi.yurpc.registry.LocalRegistry;
import com.yupi.yurpc.server.VertHttpServer;

/**
 * @author cw
 * @description 简易服务提供者示例
 * @create 2025-09-15 15:57
 **/
public class EsayProviderExample {
    public static void main(String[] args) {
        //注册服务
        LocalRegistry.register(UserService.class.getName(),UserServiceImpl.class);
        VertHttpServer vertHttpServer = new VertHttpServer();
        vertHttpServer.doStart(8081);
    }
}
