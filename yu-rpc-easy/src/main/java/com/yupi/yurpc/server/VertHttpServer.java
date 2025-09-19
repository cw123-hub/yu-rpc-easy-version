package com.yupi.yurpc.server;


import io.vertx.core.Vertx;

/**
 * @author cw
 * @description
 * @create 2025-09-15 16:16
 **/
public class VertHttpServer implements HttpServer {

    public void doStart(int port) {
        //创建vertx实例
        Vertx vertx = Vertx.vertx();
        //创建http服务器
        io.vertx.core.http.HttpServer server = vertx.createHttpServer();
        server.requestHandler(new HttpServerHandler());

        //启动服务并且监听指定端口
        server.listen(port, result -> {
            if (result.succeeded()) {
                System.out.println("Server started on port " + port);
            } else
                System.err.println("Failed to start server: " + result.cause().getMessage());
        });


    }
}