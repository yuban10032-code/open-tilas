package com.yuban;

/**
 * ============================================================================
 * Spring Bean 详解
 * ============================================================================
 *
 * 一、Bean 的定义（什么是 Bean）
 * ----------------------------------------------------------------------------
 * Bean 是 Spring 框架中被 Spring 容器管理的对象。
 * 简单来说：任何被 Spring 容器实例化、组装、管理的 Java 对象，都称为 Bean。
 *
 * 定义方式有两种：
 *   1) 注解方式（推荐）：在类上加 @Component / @Service / @Repository / @Controller 等
 *   2) 配置类方式：在 @Configuration 类中，用 @Bean 注解的方法返回值
 *
 * 二、Bean 的作用域（Scope）—— 单例 vs 多例
 * ----------------------------------------------------------------------------
 *
 * 【singleton】单例（默认值）
 *   - 定义：Spring 容器中只有一个实例，所有请求共享同一个对象
 *   - 适用：无状态的服务类，如 Service、Mapper、工具类
 *   - 特点：容器启动时创建（默认），也可用 @Lazy 延迟加载
 *   - 写法：
 *       @Scope("singleton")  或  不写（默认就是 singleton）
 *
 * 【prototype】多例
 *   - 定义：每次获取 Bean 时，Spring 都创建一个新的实例
 *   - 适用：有状态的对象，每次使用都需要新的对象
 *   - 特点：使用时才创建，容器不负责销毁
 *   - 写法：
 *       @Scope("prototype")
 *       @Component
 *       public class MyBean { }
 *
 * 【request】（Web 环境）
 *   - 每个 HTTP 请求创建一个实例，请求结束后销毁
 *   - 写法：@Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)
 *
 * 【session】（Web 环境）
 *   - 每个 HTTP Session 创建一个实例，Session 结束后销毁
 *   - 写法：@Scope("session")
 *
 * 【application】（Web 环境）
 *   - 整个 ServletContext 生命周期内只有一个实例
 *   - 写法：@Scope("application")
 *
 * 三、定义 Bean 的常用注解
 * ----------------------------------------------------------------------------
 *
 * 【@Component】通用组件注解
 *   - 作用：标记一个类为 Spring Bean，交给容器管理
 *   - 使用：任意普通类上
 *   - 示例：
 *       @Component
 *       public class MyUtils { }
 *
 * 【@Service】业务层注解
 *   - 作用：标记业务逻辑层（Service层），本质和 @Component 一样，但语义更清晰
 *   - 使用：Service 实现类上
 *   - 示例：
 *       @Service
 *       public class EmpServiceImpl implements EmpService { }
 *
 * 【@Repository】数据层注解
 *   - 作用：标记数据访问层（DAO/Mapper层），自动转换数据库异常为 Spring 异常
 *   - 使用：Mapper / Dao 类上
 *   - 示例：
 *       @Repository
 *       public class EmpDaoImpl implements EmpDao { }
 *   - 注意：MyBatis 的 @Mapper 已经让接口被扫描，通常不需要再写 @Repository
 *
 * 【@Controller / @RestController】控制层注解
 *   - @Controller：标记 MVC 控制器，返回视图名
 *   - @RestController：@Controller + @ResponseBody 的组合，返回 JSON 数据
 *   - 使用：Controller 类上
 *   - 示例：
 *       @RestController
 *       @RequestMapping("/emps")
 *       public class EmpController { }
 *
 * 【@Configuration + @Bean】配置类方式定义 Bean
 *   - @Configuration：标记一个类为配置类
 *   - @Bean：标记方法的返回值作为 Bean 放入容器
 *   - 适用：第三方库的类（无法在其源码上加 @Component）
 *   - 示例：
 *       @Configuration
 *       public class MyConfig {
 *           @Bean
 *           public RestTemplate restTemplate() {
 *               return new RestTemplate();
 *           }
 *       }
 *
 * 【@Scope】指定作用域
 *   - 配合上面的注解使用，控制 Bean 是单例还是多例
 *   - 示例：
 *       @Component
 *       @Scope("prototype")
 *       public class PrototypeBean { }
 *
 * 【@Lazy】延迟加载
 *   - 作用：Bean 不在容器启动时创建，第一次使用时才创建
 *   - 适用：启动耗时较长的 Bean，或不常用的 Bean
 *   - 示例：
 *       @Component
 *       @Lazy
 *       public class HeavyBean { }
 *
 * 【@PostConstruct】初始化方法
 *   - 作用：Bean 创建并注入依赖后执行的方法，用于初始化操作
 *   - 示例：
 *       @PostConstruct
 *       public void init() {
 *           System.out.println("Bean 初始化完成");
 *       }
 *
 * 【@PreDestroy】销毁方法
 *   - 作用：Bean 销毁前执行的方法，用于资源释放
 *   - 示例：
 *       @PreDestroy
 *       public void destroy() {
 *           System.out.println("Bean 即将销毁");
 *       }
 *
 * 【@Autowired】自动注入
 *   - 作用：按类型自动注入依赖的 Bean
 *   - 位置：构造器、Setter、字段上
 *   - 示例：
 *       @Service
 *       public class EmpServiceImpl {
 *           @Autowired
 *           private EmpMapper empMapper;
 *       }
 *
 * 【@Resource】自动注入（JDK 标准）
 *   - 作用：默认按名称注入，名称找不到再按类型
 *   - 示例：
 *       @Resource(name = "empMapper")
 *       private EmpMapper empMapper;
 *
 * 【@Qualifier】指定 Bean 名称
 *   - 作用：当同类型的 Bean 有多个时，指定用哪一个
 *   - 配合 @Autowired 使用
 *   - 示例：
 *       @Autowired
 *       @Qualifier("empServiceImpl")
 *       private EmpService empService;
 *
 * 【@Value】注入配置属性
 *   - 作用：从 application.yml / application.properties 中读取配置值
 *   - 示例：
 *       @Value("${server.port}")
 *       private Integer port;
 *
 *       @Value("${aliyun.oss.endpoint}")
 *       private String endpoint;
 *
 * 四、Bean 的生命周期
 * ----------------------------------------------------------------------------
 *
 * 单例 Bean（singleton）生命周期：
 *
 *   1. 实例化：new 对象（构造器执行）
 *   2. 属性赋值：@Autowired 注入依赖
 *   3. 初始化：@PostConstruct 方法执行
 *   4. 使用中：业务方法被调用
 *   5. 销毁前：@PreDestroy 方法执行
 *   6. 销毁：GC 回收
 *
 *   图示：
 *      容器启动 → 实例化 → 依赖注入 → @PostConstruct → 可用状态
 *                                                          ↓
 *      容器关闭 → @PreDestroy → 销毁
 *
 * 多例 Bean（prototype）生命周期：
 *
 *   1. 获取时：new 对象 → 依赖注入 → @PostConstruct
 *   2. 使用后：Spring 不管理销毁，由 JVM GC 回收（没有 @PreDestroy）
 *
 * 五、依赖注入的三种方式
 * ----------------------------------------------------------------------------
 *
 * 【方式一：字段注入（最常用）】
 *   @Service
 *   public class EmpServiceImpl {
 *       @Autowired
 *       private EmpMapper empMapper;
 *   }
 *   优点：简洁方便
 *  缺点：不能用 final，不利于单元测试
 *
 * 【方式二：Setter 注入】
 *   @Service
 *   public class EmpServiceImpl {
 *       private EmpMapper empMapper;
 *
 *       @Autowired
 *       public void setEmpMapper(EmpMapper empMapper) {
 *           this.empMapper = empMapper;
 *       }
 *   }
 *   优点：可选依赖，可以在运行中重新设置
 *   缺点：代码稍多
 *
 * 【方式三：构造器注入（Spring 官方推荐）】
 *   @Service
 *   public class EmpServiceImpl {
 *       private final EmpMapper empMapper;
 *
 *       @Autowired  // Spring 4.3+ 可以省略
 *       public EmpServiceImpl(EmpMapper empMapper) {
 *           this.empMapper = empMapper;
 *       }
 *   }
 *   优点：
 *     - 可以用 final，保证依赖不可变
 *     - 依赖明确，一目了然
 *     - 有利于单元测试（容易 mock）
 *     - 循环依赖在启动时就能发现
 *
 * 六、实际项目中的完整示例
 * ----------------------------------------------------------------------------
 *
 * // 1. 配置类定义第三方 Bean
 * @Configuration
 * public class WebConfig {
 *
 *     @Bean
 *     public RestTemplate restTemplate() {
 *         return new RestTemplate();
 *     }
 *
 *     @Bean
 *     @Scope("prototype")  // 每次使用都创建新的
 *     public SimpleDateFormat dateFormat() {
 *         return new SimpleDateFormat("yyyy-MM-dd");
 *     }
 * }
 *
 * // 2. Service 层（单例、构造器注入）
 * @Service
 * public class EmpServiceImpl implements EmpService {
 *
 *     private final EmpMapper empMapper;
 *     private final EmpExprMapper empExprMapper;
 *
 *     public EmpServiceImpl(EmpMapper empMapper, EmpExprMapper empExprMapper) {
 *         this.empMapper = empMapper;
 *         this.empExprMapper = empExprMapper;
 *     }
 *
 *     @PostConstruct
 *     public void init() {
 *         System.out.println("EmpServiceImpl 初始化完成");
 *     }
 *
 *     @PreDestroy
 *     public void cleanup() {
 *         System.out.println("EmpServiceImpl 即将销毁");
 *     }
 * }
 *
 * // 3. 多例 Bean 示例
 * @Component
 * @Scope("prototype")
 * public class ReportGenerator {
 *
 *     private int counter = 0;
 *
 *     public String generate() {
 *         counter++;
 *         return "Report-" + counter;
 *     }
 * }
 *
 * // 使用多例 Bean：
 * @Service
 * public class ReportService {
 *     @Autowired
 *     private ObjectFactory<ReportGenerator> factory;
 *
 *     public void createReport() {
 *         ReportGenerator g1 = factory.getObject();  // 新实例
 *         ReportGenerator g2 = factory.getObject();  // 又一个新实例
 *     }
 * }
 *
 * 七、Bean 的命名规则
 * ----------------------------------------------------------------------------
 *
 * 默认名称：类名的首字母小写
 *   - EmpServiceImpl → empServiceImpl
 *   - MyUtils → myUtils
 *
 * 自定义名称：
 *   @Component("myCustomName")
 *   public class MyBean { }
 *
 *   @Bean(name = "restTemplateV2")
 *   public RestTemplate restTemplate() { ... }
 *
 * 八、重要注意事项
 * ----------------------------------------------------------------------------
 *
 * 1. 单例 Bean 中不要持有可变状态（除非用 ThreadLocal）
 *    错误示例：
 *        @Service
 *        public class BadService {
 *            private int count = 0;  // 多线程下会出问题！
 *        }
 *
 * 2. 多例 Bean 注入到单例 Bean 中时，需要用代理
 *    解决方式：
 *        @Scope(value = "prototype", proxyMode = ScopedProxyMode.TARGET_CLASS)
 *
 * 3. @Autowired 按类型注入，如果同类型有多个 Bean，会报错
 *    解决：用 @Primary 标记首选，或用 @Qualifier 指定名称
 *
 * 4. Spring Boot 自动扫描规则：
 *    - 默认扫描启动类所在包及其子包
 *    - 如果 Bean 在扫描路径外，需要用 @ComponentScan 指定
 *
 * 5. 条件化 Bean（根据配置决定是否创建）：
 *    @ConditionalOnProperty(name = "feature.enabled", havingValue = "true")
 *    @Component
 *    public class ConditionalBean { }
 *
 * ============================================================================
 */
public class Bean {

    // 这是一个空类，仅用于存放上面的 Spring Bean 知识注释
    // 实际项目中，Bean 是由 Spring 容器管理的对象，不需要手动 new

}
