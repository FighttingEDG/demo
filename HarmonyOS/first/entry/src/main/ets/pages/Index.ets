// 数组定义
let arrString: string[] = ['你好', '我是小白']

function start() {
}

// 箭头函数立即调用
(() => {
  arrString.forEach((item, index) => {
    console.log(`数据${index}`, item)
  })
})();
start();

// 箭头函数传值
let buy = (num1: number, num2: number) => {
  let total = num1 + num2
  return total;
}
let num = buy(1, 2)
console.log('和为：', num)

// 接口定义对象
interface obj {
  name: string,
  age: number
}

// 使用接口作为类型定义数据
let objEntry: obj = {
  name: '杨幂',
  age: 18
}
console.log('对象', objEntry.name)
// 接口定义方法
interface funInterface {
  fun: (str: string) => string,
  fun2: (num: number) => number
}

let funEntry: funInterface = {
  fun: (str: string) => {
    return str
  },
  fun2: (num: number) => {
    return num
  }
}
console.log('文字：', funEntry.fun('文字'));
console.log('数字：', funEntry.fun2(23))

// 联合类型，变量可以是多个数据类型
let numOrStr: number | string = 100
console.log('数字', numOrStr)
numOrStr = '蛇墩墩'
console.log('文字', numOrStr)
// 联合类型的变量可以是一组数据内选择
let gender: 'man' | 'woman' = 'man'
console.log('默认', gender)
gender = 'woman'
console.log('女', gender)

// 枚举
enum themeColor {
  Red = '#ff0334',
  Orange = '#f78899',
  Green = '#489a99'
}
let color: themeColor = themeColor.Red
console.log('颜色：', color)

@Entry
@Component
struct Index {
  @State message: string = '黑马';

  build() {
    RelativeContainer() {
      Text(this.message)
        .id('HelloWorld')
        .fontSize($r('app.float.page_text_font_size'))
        .fontWeight(FontWeight.Bold)
        .fontColor(Color.Red)
        .alignRules({
          center: { anchor: '__container__', align: VerticalAlign.Center },
          middle: { anchor: '__container__', align: HorizontalAlign.Center }
        })
        .onClick(() => {
          this.message = 'Welcome';
        })
    }
    .height('100%')
    .width('100%')
  }
}