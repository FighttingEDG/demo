    // router入口，配置router
    import Login from '../page/login/index.jsx'
    import Article from '../page/article/index.jsx'
    import LoginSon from '../page/login/loginson/loginson.jsx'
    import { createBrowserRouter } from 'react-router-dom'
    import { AuthRoute } from '../component/AuthRoute.jsx'
    import NotFound from '../page/notfound/404.jsx'
    const router = createBrowserRouter([
        {
            // param传参需要占位符
            path: '/login',
            element: <AuthRoute><Login /></AuthRoute>,
            children: [
                {
                    path: 'loginson',
                    element: <AuthRoute><LoginSon /></AuthRoute>
                }
            ]
        },
        {
            path: '/article',
            element: <Article />
        },
        {
            path: '/404',
            element: <NotFound />
        },
    ])
    export default router;