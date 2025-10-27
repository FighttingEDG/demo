// 闭包函数
function createCounter() {
    let count = 0;
    return {
        increment: function () {
            count++;
            console.log(count)
        },
        decrement: function () {
            count--;
            console.log(count)
        },
        getCount: function () {
            console.log(count);
        }
    }
}
// 单独创建使用一个counter1
const counter1 = createCounter();

document.getElementById('increment').addEventListener('click', () => {
    counter1.increment();
})
document.getElementById('decrement').addEventListener('click', () => {
    counter1.decrement();
})
document.getElementById('count').addEventListener('click', () => {
    counter1.getCount();
})