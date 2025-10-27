// 引入 ws 库
const WebSocket = require('ws');

// 创建 WebSocket 服务器并监听 8080 端口
const wss = new WebSocket.Server({ port: 8080 });

wss.on('connection', function connection(ws) {
  console.log('运行页面，客户端已连接');
  
  // 监听客户端发送的消息
  ws.on('message', function incoming(message) {
    console.log('客户端发送消息了', message);
    // 向客户端发送消息
    ws.send('我-服务器向客户端发送消息了');
  });

  // 监听客户端断开连接
  ws.on('close', () => {
    console.log('客户端断开连接了');
  });
});