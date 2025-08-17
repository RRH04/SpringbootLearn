// BankAccountServiceTest.java
import com.Learn.BankAccountService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;


//断言工具类 Assertions 用来测试结果和业务逻辑测试
@DisplayName("银行账户服务测试") // 测试类 名称
public class BankAccountServiceTest {

    private BankAccountService service;
    @BeforeAll  // 测试类开始时执行
    static void init() {
        System.out.println("测试开始");
    }
    @AfterAll
    static void destroy() {
        System.out.println("测试结束");
    }

    @BeforeEach
    @DisplayName("初始化测试数据")
    void setUp() {
        service = new BankAccountService();
        service.createAccount("1001", "张三", 1000.0);
        service.createAccount("1002", "李四", 500.0);
    }
    @DisplayName("清理测试数据")
    @AfterEach
    void tearDown() {
        System.out.println("单元测试结束");
    }

    @Test
    @DisplayName("存款成功")
    void deposit_shouldIncreaseBalance() {
        service.deposit("1001", 200.0);
        assertEquals(1200.0, service.getAccount("1001").getBalance());
    }

    @Test
    @DisplayName("取款成功")
    void withdraw_shouldDecreaseBalance() {
        service.withdraw("1001", 300.0);
        assertEquals(700.0, service.getAccount("1001").getBalance());
    }

    @Test
    @DisplayName("余额不足时取款应抛出异常")
    void withdraw_insufficientFunds_shouldThrow() {
        assertThrows(IllegalStateException.class, () -> {
            service.withdraw("1001", 2000.0);
        });
    }

    @Test
    @DisplayName("转账成功")
    void transfer_shouldMoveMoney() {
        service.transfer("1001", "1002", 300.0);
        assertEquals(700.0, service.getAccount("1001").getBalance());
        assertEquals(800.0, service.getAccount("1002").getBalance());
    }

    @Test
    @DisplayName("账户不存在应抛出异常")
    void getAccount_notExists_shouldThrow() {
        assertThrows(IllegalArgumentException.class, ()-> {service.getAccount("1003");});
    }
}