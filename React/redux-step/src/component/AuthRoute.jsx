// 路由高阶组件
import { Navigate } from "react-router-dom";

export function AuthRoute({ children }) {
    if (localStorage.getItem('token')) {
        return <>{children}</>
    } else {
        return <Navigate to="/login" replace />
    }
}