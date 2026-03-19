# Java核心概念

## 1. 基本语法

### 1.1 数据类型
- **基本数据类型**：
  - 整数类型：byte (1字节), short (2字节), int (4字节), long (8字节)
  - 浮点类型：float (4字节), double (8字节)
  - 字符类型：char (2字节)
  - 布尔类型：boolean (1位)
- **引用数据类型**：
  - 类 (Class)
  - 接口 (Interface)
  - 数组 (Array)

### 1.2 变量与常量
- **变量声明**：`数据类型 变量名 = 值;`
- **常量声明**：`final 数据类型 常量名 = 值;`
- **作用域**：局部变量、成员变量、静态变量

### 1.3 运算符
- **算术运算符**：+, -, *, /, %, ++, --
- **关系运算符**：==, !=, >, <, >=, <=
- **逻辑运算符**：&&, ||, !
- **位运算符**：&, |, ^, ~, <<, >>, >>>
- **赋值运算符**：=, +=, -=, *=, /=, %=
- **条件运算符**：条件 ? 表达式1 : 表达式2

### 1.4 控制流
- **条件语句**：if-else, switch-case
- **循环语句**：for, while, do-while, for-each
- **跳转语句**：break, continue, return

## 2. 面向对象编程

### 2.1 类与对象
- **类**：定义对象的模板，包含属性和方法
- **对象**：类的实例
- **构造方法**：创建对象时调用的特殊方法
- **this关键字**：引用当前对象
- **static关键字**：修饰静态成员，属于类而非实例

### 2.2 继承
- **extends关键字**：实现类的继承
- **super关键字**：引用父类成员
- **方法重写**：子类重写父类方法
- **final关键字**：修饰类、方法或变量，使其不可修改

### 2.3 多态
- **编译时多态**：方法重载
- **运行时多态**：方法重写
- **向上转型**：子类对象赋值给父类引用
- **向下转型**：父类引用转换为子类类型

### 2.4 抽象类与接口
- **抽象类**：使用abstract关键字，不能实例化，可包含抽象方法和具体方法
- **接口**：使用interface关键字，只包含抽象方法（Java 8+支持默认方法和静态方法）
- **实现接口**：使用implements关键字

### 2.5 封装
- **访问修饰符**：private, default, protected, public
- **getter和setter方法**：用于访问和修改私有属性

### 2.6 内部类
- **成员内部类**：定义在类内部的类
- **局部内部类**：定义在方法内部的类
- **匿名内部类**：没有名字的内部类
- **静态内部类**：使用static修饰的内部类

## 3. 异常处理

### 3.1 异常类型
- **Checked异常**：编译时检查的异常，必须处理
- **Unchecked异常**：运行时异常，可选择处理
- **Error**：严重错误，通常不需要处理

### 3.2 异常处理机制
- **try-catch-finally**：捕获和处理异常
- **throws关键字**：声明方法可能抛出的异常
- **throw关键字**：手动抛出异常
- **自定义异常**：继承Exception或RuntimeException

## 4. 集合框架

### 4.1 集合接口
- **Collection**：所有集合的根接口
  - **List**：有序集合，允许重复元素
    - ArrayList：基于数组的实现
    - LinkedList：基于链表的实现
    - Vector：线程安全的ArrayList
  - **Set**：无序集合，不允许重复元素
    - HashSet：基于哈希表的实现
    - TreeSet：基于红黑树的实现
    - LinkedHashSet：有序的HashSet
  - **Queue**：队列接口
    - LinkedList：实现了Queue接口
    - PriorityQueue：优先级队列
- **Map**：键值对集合
  - HashMap：基于哈希表的实现
  - TreeMap：基于红黑树的实现
  - LinkedHashMap：有序的HashMap
  - Hashtable：线程安全的HashMap

### 4.2 泛型
- **泛型类**：`class 类名<T>`
- **泛型方法**：`public <T> 返回类型 方法名(T 参数)`
- **类型通配符**：`?`, `? extends T`, `? super T`

## 5. 输入输出

### 5.1 字节流
- **InputStream**：字节输入流基类
- **OutputStream**：字节输出流基类
- **FileInputStream**：从文件读取字节
- **FileOutputStream**：向文件写入字节

### 5.2 字符流
- **Reader**：字符输入流基类
- **Writer**：字符输出流基类
- **FileReader**：从文件读取字符
- **FileWriter**：向文件写入字符

### 5.3 缓冲流
- **BufferedReader**：带缓冲区的字符输入流
- **BufferedWriter**：带缓冲区的字符输出流
- **BufferedInputStream**：带缓冲区的字节输入流
- **BufferedOutputStream**：带缓冲区的字节输出流

### 5.4 对象序列化
- **Serializable接口**：标记接口，实现序列化
- **ObjectOutputStream**：对象输出流
- **ObjectInputStream**：对象输入流

## 6. 多线程

### 6.1 线程创建
- **继承Thread类**
- **实现Runnable接口**
- **实现Callable接口**（Java 5+）

### 6.2 线程状态
- 新建（New）
- 就绪（Runnable）
- 运行（Running）
- 阻塞（Blocked）
- 等待（Waiting）
- 超时等待（Timed Waiting）
- 终止（Terminated）

### 6.3 线程同步
- **synchronized关键字**：同步方法或代码块
- **Lock接口**：显式锁（Java 5+）
- **volatile关键字**：保证变量的可见性
- **ThreadLocal**：线程本地变量

### 6.4 线程通信
- **wait()**：使线程等待
- **notify()**：唤醒等待的线程
- **notifyAll()**：唤醒所有等待的线程
- **CountDownLatch**：倒计时门闩
- **CyclicBarrier**：循环屏障
- **Semaphore**：信号量

## 7. 反射

### 7.1 Class类
- **获取Class对象**：`Class.forName()`, `对象.getClass()`, `类型.class`
- **反射API**：
  - `getFields()`：获取公共字段
  - `getMethods()`：获取公共方法
  - `getConstructors()`：获取公共构造方法
  - `newInstance()`：创建实例
  - `invoke()`：调用方法

## 8. 注解

### 8.1 内置注解
- **@Override**：标记方法重写
- **@Deprecated**：标记已过时的元素
- **@SuppressWarnings**：抑制警告
- **@FunctionalInterface**：标记函数式接口（Java 8+）
- **@SafeVarargs**：标记安全的可变参数（Java 7+）

### 8.2 元注解
- **@Target**：指定注解的适用目标
- **@Retention**：指定注解的保留策略
- **@Documented**：标记注解会被文档化
- **@Inherited**：标记注解可被继承
- **@Repeatable**：标记注解可重复使用（Java 8+）

### 8.3 自定义注解
- `@interface 注解名 { 元素声明 }`

## 9. Lambda表达式与函数式接口（Java 8+）

### 9.1 Lambda表达式
- **语法**：`(参数列表) -> { 方法体 }`
- **使用场景**：替代匿名内部类

### 9.2 函数式接口
- **定义**：只有一个抽象方法的接口
- **内置函数式接口**：
  - `Function<T, R>`：接收T类型参数，返回R类型结果
  - `Consumer<T>`：接收T类型参数，无返回值
  - `Supplier<T>`：无参数，返回T类型结果
  - `Predicate<T>`：接收T类型参数，返回boolean值
  - `BiFunction<T, U, R>`：接收T和U类型参数，返回R类型结果

## 10. Stream API（Java 8+）

### 10.1 Stream创建
- `Collection.stream()`
- `Arrays.stream()`
- `Stream.of()`
- `Stream.generate()`
- `Stream.iterate()`

### 10.2 Stream操作
- **中间操作**：filter, map, sorted, distinct, limit, skip
- **终端操作**：forEach, collect, reduce, count, anyMatch, allMatch, noneMatch, findFirst, findAny

## 11. 模块化系统（Java 9+）

### 11.1 模块定义
- **module-info.java**：定义模块
- **exports**：导出包
- **requires**：依赖其他模块
- **uses**：使用服务
- **provides**：提供服务实现

## 12. 日期时间API（Java 8+）

### 12.1 核心类
- **LocalDate**：日期
- **LocalTime**：时间
- **LocalDateTime**：日期时间
- **Instant**：时间戳
- **Duration**：时间间隔
- **Period**：日期间隔
- **DateTimeFormatter**：日期时间格式化

## 13. 其他核心概念

### 13.1 包装类
- **Integer**, **Double**, **Boolean**等：基本数据类型的包装类
- **自动装箱**：基本类型自动转换为包装类
- **自动拆箱**：包装类自动转换为基本类型

### 13.2 枚举
- **enum关键字**：定义枚举类型
- **枚举常量**：枚举类型的实例

### 13.3 字符串
- **String类**：不可变字符串
- **StringBuilder**：可变字符串，非线程安全
- **StringBuffer**：可变字符串，线程安全

### 13.4 数学工具类
- **Math**：数学运算方法
- **Random**：随机数生成
- **BigInteger**：大整数
- **BigDecimal**：高精度小数

### 13.5 网络编程
- **Socket**：网络套接字
- **ServerSocket**：服务器套接字
- **URL**：统一资源定位符
- **HttpURLConnection**：HTTP连接

### 13.6 数据库操作
- **JDBC**：Java数据库连接
- **Connection**：数据库连接
- **Statement**：SQL语句执行
- **PreparedStatement**：预编译SQL语句
- **ResultSet**：结果集

## 14. 最佳实践

### 14.1 编码规范
- **命名规范**：类名使用驼峰命名法，方法和变量使用小写驼峰命名法，常量使用大写字母加下划线
- **代码风格**：适当的缩进和空行，合理的注释

### 14.2 性能优化
- **使用StringBuilder处理字符串拼接**
- **合理使用集合**：根据场景选择合适的集合实现
- **避免频繁创建对象**：使用对象池或缓存
- **优化循环**：减少循环中的计算

### 14.3 安全性
- **输入验证**：验证用户输入
- **防止SQL注入**：使用PreparedStatement
- **防止XSS攻击**：对用户输入进行转义
- **安全的随机数生成**：使用SecureRandom

## 15. 常用工具类

- **Collections**：集合工具类
- **Arrays**：数组工具类
- **Objects**：对象工具类
- **System**：系统相关工具类
- **Thread**：线程相关工具类
- **TimeUnit**：时间单位工具类

---

本文档涵盖了Java的核心概念，适合有其他编程语言基础的学生快速了解Java。建议结合实际项目进行学习，通过实践加深对这些概念的理解。