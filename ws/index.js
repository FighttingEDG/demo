// 引入ws库
const WebSocket = require('ws');
// 创建WebSocket服务器并监听8888端口动作
const wss = new WebSocket.Server({port:8888});
// 监听连接事件
wss.on('connection',()=>{

})