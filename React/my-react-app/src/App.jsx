// 导入 zustand 的 create 方法用于创建状态管理store
import { create } from "zustand"

// 创建计数器相关的状态和方法
const createCounterStore = (set) => {
  return {
    // 计数器初始值
    count: 0,
    // 增加计数的方法
    inc: () => set((state) => ({ count: state.count + 1 })),
  }
}

// 创建字符串相关的状态和方法
const createStrStore = (set) => {
  return {
    // 字符串初始值
    str: '原始',
    // 修改字符串的方法
    incStr: () => set((state) => ({ str: state.str + '新加内容' })),
  }
}

// 创建全局状态管理store，合并计数器和字符串的状态
// (...obj)其实就是解构了传入的set,get,store三个参数；create自动注入的
const useStore = create((...obj) => {
  return {
    // 使用展开运算符合并两个store的状态和方法
    ...createCounterStore(...obj),
    ...createStrStore(...obj)
  }
})

// 计数器组件
function Counter() {
  // 从store中解构需要的状态和方法
  const { count, inc, str, incStr } = useStore()
  return (
    <div>
      {/* 显示计数值 */}
      <span>{count}</span>
      {/* 计数按钮 */}
      <button onClick={inc}>one up</button>
      <br />
      {/* 显示字符串 */}
      <span>{str}</span>
      {/* 修改字符串按钮 */}
      <button onClick={incStr}>改变文字</button>
    </div>
  )
}

// 根组件
const App = () => {
  return (
    // Fragment语法，避免额外的DOM节点
    <>
      <Counter />
    </>
  )
}

// 导出根组件
export default App