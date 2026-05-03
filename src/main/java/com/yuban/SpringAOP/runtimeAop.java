package com.yuban.SpringAOP;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.aspectj.lang.ProceedingJoinPoint;


// @Aspect: 声明这是一个切面类，Spring 会识别并解析里面的通知注解
@Aspect
// @Slf4j: Lombok 提供的日志注解，自动生成 log 对象，可以直接用 log.info() 等
@Slf4j
// @Component: 把当前类交给 Spring 容器管理，否则切面不会生效
@Component
public class runtimeAop {

    /**
     * @Pointcut: 定义切点（切入点），也就是告诉 Spring "哪些方法需要被拦截"
     *
     * 有两种切入点表达式--execution（包名），--annotation（注解名）
     *
     * execution(* com.yuban.service.impl.*.*(..)) 的含义：
     *   - *表示单个独立的任意符号，可以通配任意返回值、包名、类名、方法名、任意类型的一个参数
     *   - 第一个 * : 任意返回值类型
     *   - com.yuban.service.impl : 包路径
     *   - 第二个 * : impl 包下的任意类
     *   - 第三个 * : 类中的任意方法
     *   - (..) : 任意参数列表
     *   - .. 多个连续的任意符号
     *   - 可以加逻辑运算符，&&且，||或，！非
     * 简单说：拦截 service.impl 包下所有类的所有方法
     */
    @Pointcut("execution(* com.yuban.service.impl.*.*(..))")
    public void pt(){}  // pt() 是切点的名字，供下面的通知引用

    /**
     * @Around: 环绕通知，是功能最强的通知类型
     * 特点：可以在目标方法执行前后都插入逻辑，并且能控制目标方法是否执行
     * "pt()" 表示使用上面定义的切点，即拦截那些方法
     *
     * ProceedingJoinPoint: 是环绕通知的核心参数，只有它才能调用 proceed() 执行目标方法
     * 注意：ProceedingJoinPoint 只能用于 @Around，其他通知用 JoinPoint
     */
    @Around("pt()")
    public Object RecordRuntimeAspect(ProceedingJoinPoint pjp) throws Throwable {
        // 目标方法执行前的逻辑：记录开始时间
        log.info("开始");
        long begin = System.currentTimeMillis();

        // pjp.proceed(): 执行目标方法（真正调用被拦截的业务方法）
        // 如果不调用 proceed()，目标方法不会执行，就像被"拦截"了一样
        // proceed() 会返回目标方法的返回值，需要把它返回给调用方，否则外部拿不到结果
        Object result = pjp.proceed();

        // 目标方法执行后的逻辑：计算并打印耗时
        long end = System.currentTimeMillis();
        log.info("用时：{}ms", end - begin);

        // 把目标方法的返回值返回给调用方，保证业务逻辑正常
        return result;
    }
}


/*
 * ============================================================================
 *  Spring AOP 其他常用通知注解说明
 * ============================================================================
 *
 * 一、@Before（前置通知）
 *    作用：在目标方法执行之前运行
 *    特点：无法阻止目标方法执行，常用于权限校验、参数日志记录
 *    参数：JoinPoint（不是 ProceedingJoinPoint，不能调用 proceed()）
 *
 *    示例：
 *    @Before("pt()")
 *    public void beforeLog(JoinPoint jp) {
 *        // 获取目标方法名
 *        String methodName = jp.getSignature().getName();
 *        // 获取方法参数
 *        Object[] args = jp.getArgs();
 *        log.info("[前置通知] 方法 {} 开始执行，参数：{}", methodName, Arrays.toString(args));
 *    }
 *
 * ----------------------------------------------------------------------------
 *
 * 二、@After（后置通知 / 最终通知）
 *    作用：在目标方法执行之后运行，**无论是否抛异常都会执行**
 *    特点：类似 finally 块，常用于资源释放、清理工作
 *    注意：不能获取目标方法的返回值
 *
 *    示例：
 *    @After("pt()")
 *    public void afterLog(JoinPoint jp) {
 *        log.info("[后置通知] 方法 {} 执行完毕（不管成功还是失败）", jp.getSignature().getName());
 *    }
 *
 * ----------------------------------------------------------------------------
 *
 * 三、@AfterReturning（返回通知）
 *    作用：在目标方法**正常返回后**执行，如果方法抛异常则不执行
 *    特点：可以获取目标方法的返回值
 *    属性：returning = "result"，把返回值绑定到参数名上
 *
 *    示例：
 *    @AfterReturning(value = "pt()", returning = "result")
 *    public void afterReturningLog(JoinPoint jp, Object result) {
 *        // result 就是目标方法的返回值
 *        log.info("[返回通知] 方法 {} 返回结果：{}", jp.getSignature().getName(), result);
 *    }
 *
 * ----------------------------------------------------------------------------
 *
 * 四、@AfterThrowing（异常通知）
 *    作用：在目标方法**抛出异常后**执行，方法正常返回则不执行
 *    特点：可以获取抛出的异常对象，常用于异常日志记录、告警
 *    属性：throwing = "ex"，把异常对象绑定到参数名上
 *
 *    示例：
 *    @AfterThrowing(value = "pt()", throwing = "ex")
 *    public void afterThrowingLog(JoinPoint jp, Exception ex) {
 *        log.error("[异常通知] 方法 {} 发生异常：{}", jp.getSignature().getName(), ex.getMessage());
 *    }
 *
 * ----------------------------------------------------------------------------
 *
 * 五、通知执行顺序（同一个切点有多个通知时）
 *
 *    正常情况：
 *        @Before → 目标方法 → @AfterReturning → @After
 *
 *    异常情况：
 *        @Before → 目标方法（抛异常）→ @AfterThrowing → @After
 *
 *    @Around 包裹整个流程：
 *        环绕前逻辑 → @Before → 目标方法 → @AfterReturning → @After → 环绕后逻辑
 *
 * ----------------------------------------------------------------------------
 *
 * 六、JoinPoint 常用方法
 *
 *    jp.getSignature().getName()    // 获取方法名
 *    jp.getArgs()                   // 获取方法参数数组
 *    jp.getTarget()                 // 获取被代理的目标对象
 *    jp.getClass()                  // 获取目标类
 *
 * ============================================================================
 */