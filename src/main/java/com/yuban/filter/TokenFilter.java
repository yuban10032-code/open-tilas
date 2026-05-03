package com.yuban.filter;

import com.yuban.utils.CurrentHolder;
import com.yuban.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;  // 导入 Servlet 规范的核心接口；* 表示导入这个包下所有类（Filter、FilterChain、ServletRequest、ServletResponse 等）
import jakarta.servlet.http.HttpServletRequest;  // HttpServletRequest 是 ServletRequest 的子类，增加了 HTTP 协议特有的方法（如 getHeader、getRequestURI）
import jakarta.servlet.http.HttpServletResponse;  // HttpServletResponse 是 ServletResponse 的子类，增加了 HTTP 特有的方法（如 setStatus、sendRedirect）
import lombok.extern.slf4j.Slf4j;  // Lombok 注解，编译时会自动生成一个名为 "log" 的 Slf4j 日志对象

import java.io.IOException;  // IOException 是输入输出异常，doFilter 方法签名要求声明这个异常


@Slf4j
public class TokenFilter implements Filter {

    // ✅ 新加：init() 方法是 Filter 接口要求的初始化方法，容器创建过滤器时会调用
    // @Override 表示这个方法是重写父接口的方法，如果方法名或参数写错了，编译器会报错提示
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {  // public 公开方法；void 无返回值；init 方法名；FilterConfig 是过滤器的配置对象；throws 声明可能抛出的异常
        // 这里暂时不需要初始化逻辑（比如读取配置文件），所以方法体为空
        // 如果以后要加逻辑（比如预热 JWT 密钥），可以写在这里
        Filter.super.init(filterConfig);  // 调用父接口 Filter 的默认 init 实现，保持规范
    }

    // @Override 表示重写父接口的 doFilter 方法
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws ServletException, IOException {
        // ServletRequest 是请求对象的父接口，功能比较基础；HttpServletRequest 是它的子类，增加了 HTTP 相关的方法
        // 这里用 (HttpServletRequest) 把父类引用强制转换为子类类型，这样才能调用 getHeader、getRequestURI 等 HTTP 方法
        HttpServletRequest request = (HttpServletRequest) servletRequest;

        // 同理，把 ServletResponse 转换为 HttpServletResponse，这样才能调用 setStatus 设置 HTTP 状态码
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        // request 是请求对象，getRequestURI() 是它的方法，作用是获取当前请求的 URI（Uniform Resource Identifier，统一资源标识符）
        // 比如浏览器访问 http://localhost:8080/login，getRequestURI() 返回的就是字符串 "/login"
        String requestURI = request.getRequestURI();

        // if 是条件判断语句；requestURI 是上面拿到的 URI 字符串；contains 是 String 类的方法，作用是判断字符串里是否包含某个子串
        // 这里判断：如果 URI 包含 "/login"，说明是登录请求
        // 登录请求不需要校验 Token（因为用户还没登录，手里没有 Token），所以直接放行
        if(requestURI.contains("/login")){
            log.info("登录请求，直接放行");

            // filterChain 是过滤器链对象，doFilter 是它的方法，作用是放行请求，让请求继续往后走
            // 下一个环节可能是另一个过滤器，也可能是 Controller
            // 这里传入 request 和 response（转型后的），和原始对象指向同一个内存地址
            filterChain.doFilter(request, response);

            // return 表示方法结束，立即退出 doFilter 方法，后面的代码不会执行
            // 因为登录请求已经放行了，不需要再往下校验 Token
            return;
        }

        // request.getHeader("token") 从 HTTP 请求头中取出名为 "token" 的字段值
        // 前端登录成功后，服务端会返回一个 JWT Token，前端需要在每次请求的 Header 里带上这个 token
        String token = request.getHeader("token");

        // == 是 Java 中比较两个引用是否指向同一个对象（基本类型是比较值，引用类型是比较地址）
        // token == null 表示请求头里根本没有 "token" 这个字段
        // || 是逻辑或运算符，左边条件为 true 时，右边的条件不会再判断（短路求值）
        // token.isEmpty() 是 String 类的方法，判断字符串内容是否为空（长度为 0，即 ""）
        if(token == null || token.isEmpty()){
            // 进入这个 if 块，说明请求没有带 Token，属于未授权访问
            log.info("令牌为空，响应401");

            // response 是响应对象；setStatus(401) 设置 HTTP 响应的状态码为 401
            // 前端收到 401 后，就知道用户没登录或 Token 过期了，应该跳转到登录页面
            response.setStatus(401);

            // return 结束方法，不执行后面的放行逻辑，请求在这里被拦截住，不会到达 Controller
            return;
        }

        // try-catch 是 Java 的异常处理结构；try 块里的代码如果抛出异常，会被 catch 块捕获
        // 这里用来捕获 JWT 解析失败的各种情况（Token 被篡改、过期、格式不对等）
        try{
            // JwtUtils 是自己写的工具类；parseToken 是静态方法，不需要创建对象就能调用
            // 作用：用密钥解析 JWT 字符串，验证签名是否合法
            // 如果 Token 有问题（伪造、过期等），这个方法会抛出 JwtException 异常
            Claims claims = JwtUtils.parseToken(token);//获取验证token后的返回值,Claims就是那三段的jwt
            Integer empId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);
            log.info("设置线程变量，传递id将其存入ThreadLocal,");
        }catch (Exception e){
            log.info("令牌非法，响应401");

            // 同样返回 401 状态码，告诉前端 Token 验证失败
            response.setStatus(401);

            return;
        }

        // 如果代码执行到这里，说明 try 块没有抛异常，Token 存在且合法
        log.info("令牌合法，放行");  // 记录日志，表示校验通过

        // filterChain.doFilter() 放行请求，让请求继续往后走（Controller → Service → Mapper → 数据库）
        // 这里用的是原始的 servletRequest 和 servletResponse，效果跟用 request/response 一样，因为它们引用同一个对象
        filterChain.doFilter(servletRequest, servletResponse);

        CurrentHolder.remove();
    }

    // ✅ 新加：destroy() 方法是 Filter 接口要求的销毁方法
    // 当 Servlet 容器关闭、重启或重新加载应用时，会调用这个方法来销毁过滤器实例
    @Override
    public void destroy() {  // public 公开方法；void 无返回值；destroy 是方法名，表示销毁
        // 目前不需要释放资源（比如关闭数据库连接、清理缓存等），所以方法体为空
        // 如果以后过滤器里用了线程池、连接池等需要手动关闭的资源，可以在这里释放
        Filter.super.destroy();  // 调用父接口 Filter 的默认 destroy 实现，保持规范
    }
}
