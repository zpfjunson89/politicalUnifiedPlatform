package com.renhang.iot.framwork.hand;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
;



/**
 * @program: zph
 * @description:
 * @author: 
 * @create: 
 **/
@Component
@ServerEndpoint(value = "/iot/websocket/{code}")
public class WebSocketHandler{
	private final Logger logger = LoggerFactory.getLogger(getClass());
	 /**
     * 静态变量,用来记录当前在线连接数。应该把它设计成线程安全
     */
    private final AtomicInteger onlineCount = new AtomicInteger(0);
    /**
     * 存放每个客户端对应的WebSocket对象,根据设备realPlayHandler建立session
     */
    public static ConcurrentHashMap<String, Session> sessions = new ConcurrentHashMap<>();
    /**
     * 有websocket client连接
     * @param code 
     * @param session
     */
    @OnOpen
    public void OnOpen(@PathParam("code") String code, Session session) {
        if (sessions.containsKey(code)) {
            sessions.put(code, session);
        } else {
            sessions.put(code, session);
            addOnlineCount();
        }
        logger.info("websocket connect.code: " + code);
    }

    /**
     * 连接关闭调用的方法
     *
     * @param code 
     * @param session   websocket连接对象
     */
    @OnClose
    public void onClose(@PathParam("code") String code, Session session) {
        if (sessions.containsKey(code)) {
            sessions.remove(code);
            subOnlineCount();
        }
    }

    /**
     * 发生错误
     * @param throwable e
     */
    @OnError
    public void onError(Throwable throwable) {
        throwable.printStackTrace();
    }

    /**
     * 收到客户端发来消息
     *
     * @param message 消息对象
     */
    @OnMessage
    public void onMessage(ByteBuffer message) {
    	logger.info("ByteBuffer服务端收到客户端发来的消息: {}", message);
    }

    /**
     * 收到客户端发来消息
     *
     * @param message 字符串类型消息
     */
    @OnMessage
    public void onMessage(String message) {
    	System.out.println("服务端收到客户端发来的消息:"+message);
    	logger.info("服务端收到客户端发来的消息{}",message);
    }

    /**
     * 发送所有的发送消息
     *
     * @param message 字符串类型的消息
     */
    public void sendAll(String message) {
        for (Map.Entry<String, Session> session : sessions.entrySet()) {
            session.getValue().getAsyncRemote().sendText(message);
        }
    }
    /**
     * 发送消息
     *
     * @param message 字符串类型的消息
     */
    public void sendMessage(Session session, String message) throws IOException {
        if(session != null) {
            synchronized (session) {
                session.getBasicRemote().sendText(message);
            }
        }
    }

    /**
     * 给指定的code发送消息
     *
     * @param message 字符串类型的消息
     */
    public void sendInfo(String code, String message){
    	Session session = sessions.get(code);
        try {
        	 sendMessage(session, message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 发送所有code相关的发送消息
     *
     * @param message 字符串类型的消息
     */
    public void sendAllByCode(String code,String message) {
        for (Map.Entry<String, Session> session : sessions.entrySet()) {
        	String keyStr=session.getKey();
        	if(keyStr.contains(code)){
        		session.getValue().getAsyncRemote().sendText(message);	
        	}
        }
    }
    /**
     * 发送所有code相关的发送消息,排除自己
     *
     * @param message 字符串类型的消息
     * code 接收方
     * myCode 排除方
     */
    public void sendOutAllByCode(String code,String myCode,String message) {
        for (Map.Entry<String, Session> session : sessions.entrySet()) {
        	String keyStr=session.getKey();
        	if(keyStr.contains(code)&&!keyStr.contains(myCode)){
        		session.getValue().getAsyncRemote().sendText(message);	
        	}
        }
    }
    /**
     * 发送binary消息
     *
     * @param buffer
     */
    public void sendMessage(ByteBuffer buffer) {
        for (Map.Entry<String, Session> session : sessions.entrySet()) {
            session.getValue().getAsyncRemote().sendBinary(buffer);
        }
    }

    /**
     * 发送binary消息给指定客户端
     *
     * @param code 
     * @param buffer  码流数据
     */
    public void sendMessageToOne(String code, ByteBuffer buffer) {
        //无效
        Session session = sessions.get(code);
        if (session != null) {
            synchronized (session) {
                try {
                    session.getBasicRemote().sendBinary(buffer);
                    byte[] bytes=new byte[buffer.limit()];
                    buffer.get(bytes);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } 
    }

    public void sendMessageToAll(ByteBuffer buffer) {
        for (Session session : sessions.values()) {
            synchronized (session) {
                try {
                    /**
                     * tomcat的原因,使用session.getAsyncRemote()会报Writing FULL WAITING error
                     * 需要使用session.getBasicRemote()
                     */
                    session.getBasicRemote().sendBinary(buffer);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * 主动关闭websocket连接
     *
     * @param code 
     */
    public void closeSession(String code) {
        try {
            Session session = sessions.get(code);
            if (session != null) {
                session.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * 获取当前连接数
     *
     * @return
     */
    public int getOnlineCount() {
        return onlineCount.get();
    }
    /**
     * 增加当前连接数
     *
     * @return
     */
    public int addOnlineCount() {
        return onlineCount.getAndIncrement();
    }
    /**
     * 减少当前连接数
     *
     * @return
     */
    public int subOnlineCount() {
        return onlineCount.getAndDecrement();
    }
	

}
