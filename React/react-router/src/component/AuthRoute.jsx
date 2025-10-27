// 路由高阶组件
import { Navigate } from "react-router-dom";

export function AuthRoute({ children }) {
    let token = localStorage.getItem("token");
    if (token) {
        return <>{children}</>
    } else {
        return <Navigate to="/404" replace />
    }
}