# Java 学习笔记

## 1. Java 核心概念

### 1.1 基本语法
- **数据类型**：基本数据类型（byte, short, int, long, float, double, char, boolean）和引用数据类型（类、接口、数组）
- **变量与常量**：变量声明、常量声明（final）、作用域（局部变量、成员变量、静态变量）
- **运算符**：算术运算符、关系运算符、逻辑运算符、位运算符、赋值运算符、条件运算符
- **控制流**：条件语句（if-else, switch-case）、循环语句（for, while, do-while, for-each）、跳转语句（break, continue, return）

### 1.2 面向对象编程
- **类与对象**：类是对象的模板，对象是类的实例
- **构造方法**：创建对象时调用的特殊方法
- **this关键字**：引用当前对象
- **static关键字**：修饰静态成员，属于类而非实例
- **继承**：extends关键字，实现类的继承
- **super关键字**：引用父类成员
- **方法重写**：子类重写父类方法
- **final关键字**：修饰类、方法或变量，使其不可修改
- **多态**：同一行为在不同对象上表现出不同的形态
  - 编译时多态：方法重载
  - 运行时多态：方法重写
- **抽象类与接口**：抽象类（abstract）、接口（interface）
- **封装**：访问修饰符（private, default, protected, public）、getter和setter方法
- **内部类**：成员内部类、局部内部类、匿名内部类、静态内部类

### 1.3 异常处理
- **异常类型**：Checked异常、Unchecked异常、Error
- **异常处理机制**：try-catch-finally、throws关键字、throw关键字、自定义异常

### 1.4 集合框架
- **Collection接口**：List（有序，允许重复）、Set（无序，不允许重复）、Queue（队列）
- **List实现**：ArrayList（基于数组）、LinkedList（基于链表）、Vector（线程安全）
- **Set实现**：HashSet（基于哈希表）、TreeSet（基于红黑树）、LinkedHashSet（有序）
- **Queue实现**：LinkedList、PriorityQueue（优先级队列）
- **Map接口**：键值对集合
- **Map实现**：HashMap（基于哈希表）、TreeMap（基于红黑树）、LinkedHashMap（有序）、Hashtable（线程安全）
- **泛型**：泛型类、泛型方法、类型通配符

### 1.5 输入输出
- **字节流**：InputStream、OutputStream、FileInputStream、FileOutputStream
- **字符流**：Reader、Writer、FileReader、FileWriter
- **缓冲流**：BufferedReader、BufferedWriter、BufferedInputStream、BufferedOutputStream
- **对象序列化**：Serializable接口、ObjectOutputStream、ObjectInputStream

### 1.6 多线程
- **线程创建**：继承Thread类、实现Runnable接口、实现Callable接口
- **线程状态**：新建、就绪、运行、阻塞、等待、超时等待、终止
- **线程同步**：synchronized关键字、Lock接口、volatile关键字、ThreadLocal
- **线程通信**：wait()、notify()、notifyAll()、CountDownLatch、CyclicBarrier、Semaphore

### 1.7 反射
- **Class类**：获取Class对象（Class.forName()、对象.getClass()、类型.class）
- **反射API**：getFields()、getMethods()、getConstructors()、newInstance()、invoke()

### 1.8 注解
- **内置注解**：@Override、@Deprecated、@SuppressWarnings、@FunctionalInterface、@SafeVarargs
- **元注解**：@Target、@Retention、@Documented、@Inherited、@Repeatable
- **自定义注解**：@interface 注解名 { 元素声明 }

### 1.9 Lambda表达式与函数式接口
- **Lambda表达式**：(参数列表) -> { 方法体 }
- **函数式接口**：只有一个抽象方法的接口
- **内置函数式接口**：Function<T, R>、Consumer<T>、Supplier<T>、Predicate<T>、BiFunction<T, U, R>

### 1.10 Stream API
- **Stream创建**：Collection.stream()、Arrays.stream()、Stream.of()、Stream.generate()、Stream.iterate()
- **Stream操作**：中间操作（filter, map, sorted, distinct, limit, skip）、终端操作（forEach, collect, reduce, count, anyMatch, allMatch, noneMatch, findFirst, findAny）

### 1.11 模块化系统
- **模块定义**：module-info.java、exports、requires、uses、provides

### 1.12 日期时间API
- **核心类**：LocalDate、LocalTime、LocalDateTime、Instant、Duration、Period、DateTimeFormatter

## 2. 多态详解

### 2.1 多态的定义
- 多态是面向对象编程的核心特性之一，指的是同一行为在不同对象上表现出不同的形态

### 2.2 多态的类型
- **编译时多态**：通过方法重载实现，在编译阶段确定调用哪个方法
- **运行时多态**：通过方法重写实现，在运行时根据对象的实际类型确定调用哪个方法

### 2.3 运行时多态的实现条件
1. 继承关系：存在父类和子类的继承关系
2. 方法重写：子类重写父类的方法
3. 向上转型：将子类对象赋值给父类引用

### 2.4 多态的实现原理
- **动态绑定**：编译阶段检查方法调用的合法性，运行阶段JVM根据对象的实际类型调用相应的方法实现

### 2.5 多态的优点
- 代码复用：通过父类引用统一处理不同子类对象
- 灵活性：可以轻松替换具体实现，而不需要修改调用代码
- 可扩展性：新增子类时，不需要修改现有代码
- 可维护性：代码结构更清晰，易于理解和维护
- 符合开闭原则：对扩展开放，对修改关闭

## 3. 集合框架详解

### 3.1 集合框架概述
- Java集合框架是一组用于存储和操作对象的接口和类，位于java.util包中
- 主要分为两大体系：Collection（集合）和Map（映射）

### 3.2 核心接口层次结构
- **Collection接口**：List（有序，允许重复）、Set（无序，不允许重复）、Queue（队列）
- **Map接口**：键值对映射，不继承自Collection接口

### 3.3 主要实现类
- **List**：ArrayList（基于数组，随机访问快）、LinkedList（基于链表，插入删除快）、Vector（线程安全）
- **Set**：HashSet（基于哈希表，查找快）、TreeSet（基于红黑树，有序）、LinkedHashSet（保持插入顺序）
- **Queue**：LinkedList（实现Queue接口）、PriorityQueue（优先级队列）
- **Map**：HashMap（基于哈希表，查找快）、TreeMap（基于红黑树，有序）、LinkedHashMap（保持插入顺序）、Hashtable（线程安全）

### 3.4 泛型与集合
- 泛型是Java 5引入的特性，用于在编译时提供类型安全检查
- 集合框架广泛使用泛型：List<String>、Map<String, Integer>等

### 3.5 集合工具类
- **Collections类**：提供排序、查找、同步控制、不可变集合等静态方法
- **Arrays类**：提供操作数组的静态方法，如数组转集合、集合转数组

## 4. Lambda表达式

### 4.1 Lambda表达式的基本语法
```java
(参数列表) -> { 方法体 }
```

### 4.2 Lambda表达式的本质
- Lambda表达式是Java 8引入的函数式编程特性，本质上是一个简化版的函数
- 只能用于实现函数式接口（只有一个抽象方法的接口）

### 4.3 Lambda表达式的应用场景
- **集合操作**：如removeIf、forEach、sort等
- **Stream API**：用于数据处理和转换
- **事件处理**：简化事件监听器的编写
- **线程创建**：简化Runnable接口的实现

### 4.4 Lambda表达式的优势
- 代码简洁：减少样板代码，提高可读性
- 函数作为参数：支持将函数作为参数传递给其他方法
- 闭包特性：可以访问外部作用域的变量（但变量必须是final或effectively final）
- 类型推断：编译器自动推断参数类型，减少代码冗余

## 5. Stream API

### 5.1 Stream API的基本概念
- Stream是Java 8引入的数据流处理工具，允许以声明式方式处理数据集合
- Stream不是数据结构，而是数据处理的管道

### 5.2 Stream操作类型
- **源操作**：创建Stream（stream()、parallelStream()）
- **中间操作**：返回新Stream，惰性执行（filter()、map()、sorted()等）
- **终端操作**：触发实际计算，返回结果（collect()、forEach()、count()等）

### 5.3 Stream API的优势
- 代码简洁：一行代码完成过滤和收集操作
- 功能丰富：提供多种操作，如过滤、映射、排序、去重等
- 并行处理：支持并行流，提高处理大型集合的效率
- 声明式编程：只需描述要做什么，而不是如何做

### 5.4 Stream API的应用示例
```java
// 过滤并收集
List<Task> highPriorityTasks = tasks.stream()
        .filter(task -> task.getPriority() == Task.Priority.HIGH)
        .collect(Collectors.toList());

// 数据转换
List<String> taskTitles = tasks.stream()
        .map(Task::getTitle)
        .collect(Collectors.toList());

// 分组操作
Map<String, List<Task>> tasksByCategory = tasks.stream()
        .collect(Collectors.groupingBy(Task::getCategory));
```